package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

import static org.mockito.Mockito.*;

public class ImportActionTests {
    @Mock
    private MainPresenter mockPresenter;
    @Mock
    private View mockView;
    @Mock
    private ImportRepository mockImportRepository;
    @Mock
    private SqlDataStorage mockSqlDataStorage;

    @Mock
    private Rooms mockRooms;
    private MenuAction importAction;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        this.importAction = new ImportAction(mockPresenter, mockView, mockImportRepository, mockSqlDataStorage, mockRooms);
    }

    @Test
    public void ShouldImportDataFileIntoDatabase_whenCallExecute() throws Exception {
        String path = Paths.get("src", "test", "resources", "menu", "test_input", "mma.ics").toAbsolutePath().toString();
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("C345678"),
                LocalDateTime.of(2025, 1, 15, 8, 0, 0),
                LocalDateTime.of(2025, 1, 15, 12, 30, 0),
                "C'est un test de refactoring",
                "C'est un test de refactoring"
        );
        List<String> services = List.of("Cafe et boisson", "Projecteur", "Materiel sonore");
        Map<Event, List<String>> fakeData = Map.of(event, services);

        initMockReturn(path, fakeData);

        importAction.execute();

        verify(mockView).show("Reservation importé avec succés");
        verify(mockPresenter).createCalandar();

    }

    @Test
    public void ShouldNotImportDataFileIntoDatabase_whenCallExecuteWithOverlapsEvent() throws Exception {
        String path = Paths.get("src", "test", "resources", "menu", "test_input", "mma.ics").toAbsolutePath().toString();
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("C345678"),
                LocalDateTime.of(2025, 1, 15, 8, 0, 0),
                LocalDateTime.of(2025, 1, 15, 12, 30, 0),
                "C'est un test de refactoring",
                "C'est un test de refactoring"
        );
        List<String> services = List.of("Cafe et boisson", "Projecteur", "Materiel sonore");
        Map<Event, List<String>> fakeData = Map.of(event, services);

        initMockReturnWithOverlaps(path, fakeData);

        importAction.execute();

        verify(mockView).show("\nSuperposition des réservations");
        verify(mockPresenter).createCalandar();
    }


    @Test
    public void ShouldNotImportDataFileIntoDatabase_whenCallExecuteWithOverlapsEventInFile() throws Exception {
        String path = Paths.get("src", "test", "resources", "menu", "test_input", "mmaOverlaps.ics").toAbsolutePath().toString();
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("C345678"),
                LocalDateTime.of(2025, 1, 15, 8, 0, 0),
                LocalDateTime.of(2025, 1, 15, 12, 30, 0),
                "C'est un test de refactoring",
                "C'est un test de refactoring"
        );
        Event event2 = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2025, 1, 15, 10, 0, 0),
                LocalDateTime.of(2025, 1, 15, 12, 30, 0),
                "C'est un test de refactoring",
                "C'est un test de refactoring"
        );
        List<String> services = List.of("Cafe et boisson", "Projecteur", "Materiel sonore");
        List<String> services2 = List.of("Cafe et boisson");
        Map<Event, List<String>> fakeData = new HashMap<>();
        fakeData.put(event, services);
        fakeData.put(event2, services2);

        when(mockView.getPathForImport()).thenReturn(path);
        when(mockImportRepository.importEvents(path)).thenReturn(fakeData);

        importAction.execute();

        verify(mockView).show("Erreur de l'import : il y a une superposition des events de l'import");
        verify(mockPresenter).createCalandar();
    }


    @Test
    public void ShouldReadException_whenCallExecuteWithNoExtentionICSFile() throws Exception {
        String path = Paths.get("src", "test", "resources", "menu", "test_input", "mma.txt").toAbsolutePath().toString();

        when(mockView.getPathForImport()).thenReturn(path);

        importAction.execute();

        verify(mockView).show("Le fichier doit avoir une extension .ics");
        verify(mockPresenter).createCalandar();
    }
    @Test
    public void ShouldReadException_whenCallExecuteWithNoFile() throws Exception {
        String path = Paths.get("src", "test", "resources", "menu", "test_input", "noFound.ics").toAbsolutePath().toString();

        when(mockView.getPathForImport()).thenReturn(path);

        importAction.execute();

        verify(mockView).show("Chemin invalide ou fichier illisible : " + path);
        verify(mockPresenter).createCalandar();
    }

    @Test
    public void ShouldReadException_whenCallExecuteWithEmptyPath() throws Exception {
        when(mockView.getPathForImport()).thenReturn("");

        importAction.execute();

        verify(mockView).show("Le chemin est vide");
        verify(mockPresenter).createCalandar();
    }

    private void initMockReturn(String path, Map<Event, List<String>> fakeData) throws Exception {
        var mockRoomRepository = Mockito.mock(RoomRepository.class);
        var mockUserRepository = Mockito.mock(UserRepository.class);
        var mockServicesRepository = Mockito.mock(ServiceRepository.class);
        var mockCalendarRepository = Mockito.mock(ReservationBD.class);
        var mockReservationServiceRepository = Mockito.mock(ReservationServiceRepository.class);
        var allServices = fakeData.values().stream()
                        .flatMap(Collection::stream)
                        .collect(Collectors.toSet());

        when(mockSqlDataStorage.getRoomRepository()).thenReturn(mockRoomRepository);
        when(mockSqlDataStorage.getUserRepository()).thenReturn(mockUserRepository);
        when(mockSqlDataStorage.getServiceRepository()).thenReturn(mockServicesRepository);
        when(mockSqlDataStorage.getCalendarRepository()).thenReturn(mockCalendarRepository);
        when(mockSqlDataStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepository);

        for (var event : fakeData.keySet()) {
            when(mockRoomRepository.existsRoom(event.idRoom())).thenReturn(true);
            when(mockUserRepository.existsUser(event.matricule())).thenReturn(true);
            when(mockCalendarRepository.overlaps(event.start(), event.end())).thenReturn(false);
        }
        allServices.forEach(service -> {
            try {
                when(mockServicesRepository.existLabel(service)).thenReturn(true);
            } catch (ReadException e) {
                throw new RuntimeException(e);
            }
        });

        when(mockView.getPathForImport()).thenReturn(path);
        when(mockImportRepository.importEvents(path)).thenReturn(fakeData);
    }

    private void initMockReturnWithOverlaps(String path, Map<Event, List<String>> fakeData) throws Exception {
        var mockCalendarRepository = Mockito.mock(ReservationBD.class);
        var mockRoomRepository = Mockito.mock(RoomRepository.class);
        var mockUserRepository = Mockito.mock(UserRepository.class);
        var mockServicesRepository = Mockito.mock(ServiceRepository.class);
        var allServices = fakeData.values().stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toSet());

        when(mockSqlDataStorage.getCalendarRepository()).thenReturn(mockCalendarRepository);
        when(mockSqlDataStorage.getRoomRepository()).thenReturn(mockRoomRepository);
        when(mockSqlDataStorage.getUserRepository()).thenReturn(mockUserRepository);
        when(mockSqlDataStorage.getServiceRepository()).thenReturn(mockServicesRepository);

        for (var event : fakeData.keySet()) {
            when(mockRoomRepository.existsRoom(event.idRoom())).thenReturn(true);
            when(mockUserRepository.existsUser(event.matricule())).thenReturn(true);
            when(mockCalendarRepository.overlaps(event.start(), event.end())).thenReturn(true);
        }
        allServices.forEach(service -> {
            try {
                when(mockServicesRepository.existLabel(service)).thenReturn(true);
            } catch (ReadException e) {
                throw new RuntimeException(e);
            }
        });

        when(mockView.getPathForImport()).thenReturn(path);
        when(mockImportRepository.importEvents(path)).thenReturn(fakeData);
    }
}
