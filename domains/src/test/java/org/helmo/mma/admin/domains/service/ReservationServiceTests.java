package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ReservationServiceTests {
    @Mock
    private SqlDataStorage mockStorage;
    private ReservationService reservationService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        this.reservationService = new ReservationService(mockStorage);
    }

    @Test
    public void ShouldAddReservation_WhenCorrectEventAndNoService() throws Exception {
        var event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        List<Integer> services = Collections.emptyList();

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        ServiceRepository mockServiceRepo = mock(ServiceRepository.class);
        ReservationServiceRepository mockReservationServiceRepo = mock(ReservationServiceRepository.class);
        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(mockServiceRepo);
        when(mockStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepo);

        when(mockCalendarRepo.getID(event.idRoom().getId(), event.start(), event.end())).thenReturn(123);

        reservationService.addReservation(event, services);

        verify(mockStorage).beginTransaction();
        verify(mockCalendarRepo).addEvent(event, null, null);
        verify(mockCalendarRepo).getID(event.idRoom().getId(), event.start(), event.end());
        verify(mockStorage).commitTransaction();
    }

    @Test
    public void ShouldAddReservation_WhenCorrectEventAndService() throws Exception {
        var event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "c'est un test",
                "c'est un test"
        );
        List<Integer> services = new ArrayList<>();
        services.add(1);

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        ServiceRepository mockServiceRepo = mock(ServiceRepository.class);
        ReservationServiceRepository mockReservationServiceRepo = mock(ReservationServiceRepository.class);
        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(mockServiceRepo);
        when(mockStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepo);

        when(mockCalendarRepo.getID(event.idRoom().getId(), event.start(), event.end())).thenReturn(123);
        when(mockServiceRepo.isIdExist(1)).thenReturn(true);

        reservationService.addReservation(event, services);

        verify(mockStorage).beginTransaction();
        verify(mockCalendarRepo).addEvent(event, null, null);
        verify(mockCalendarRepo).getID(event.idRoom().getId(), event.start(), event.end());
        verify(mockServiceRepo).isIdExist(1);
        verify(mockReservationServiceRepo).addReservationService(123, 1);
        verify(mockStorage).commitTransaction();
    }

    @Test
    public void ShouldReturnListOfServiceLabels_whenReservationServiceExists() throws Exception {
        String[] data = {"2048-11-22", "LC1", "10:00"};
        LocalDateTime expectedStart = LocalDateTime.of(2048, 11, 22, 10, 0);

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        ReservationServiceRepository mockReservationServiceRepo = mock(ReservationServiceRepository.class);
        ServiceRepository mockServiceRepo = mock(ServiceRepository.class);

        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(mockServiceRepo);
        when(mockStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepo);

        when(mockCalendarRepo.getID("LC1", expectedStart)).thenReturn(123);
        when(mockReservationServiceRepo.getServices(123)).thenReturn(List.of(1, 2));
        when(mockServiceRepo.getLabel(1)).thenReturn("Micro");
        when(mockServiceRepo.getLabel(2)).thenReturn("Projecteur");

        List<String> result = reservationService.getServicesForReservation(data);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.contains("Micro"));
        assertTrue(result.contains("Projecteur"));
    }

    @Test
    public void ShouldImportEventAndLinkServicesSuccessfully() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "import test",
                "description test"
        );
        List<Event> events = List.of(event);
        Map<Event, List<String>> servicesByEvent = Map.of(event, List.of("Micro", "Projecteur"));

        RoomRepository mockRoomRepo = mock(RoomRepository.class);
        UserRepository mockUserRepo = mock(UserRepository.class);
        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        ServiceRepository mockServiceRepo = mock(ServiceRepository.class);
        ReservationServiceRepository mockReservationServiceRepo = mock(ReservationServiceRepository.class);

        when(mockStorage.getRoomRepository()).thenReturn(mockRoomRepo);
        when(mockStorage.getUserRepository()).thenReturn(mockUserRepo);
        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(mockServiceRepo);
        when(mockStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepo);

        when(mockRoomRepo.existsRoom(any())).thenReturn(true);
        when(mockUserRepo.existsUser(any())).thenReturn(true);
        when(mockServiceRepo.existLabel(anyString())).thenReturn(true);
        when(mockCalendarRepo.overlaps(any(), any())).thenReturn(false);
        when(mockServiceRepo.getId("Micro")).thenReturn(1);
        when(mockServiceRepo.getId("Projecteur")).thenReturn(2);
        when(mockCalendarRepo.getID(anyString(), any(), any())).thenReturn(456);

        reservationService.importAndAddEventWithServices(events, servicesByEvent);

        verify(mockStorage).beginTransaction();
        verify(mockCalendarRepo).addEvent(eq(event), isNull(), isNull());
        verify(mockReservationServiceRepo).addReservationService(456, 1);
        verify(mockReservationServiceRepo).addReservationService(456, 2);
        verify(mockStorage).commitTransaction();
    }

    @Test
    public void ShouldRollbackTransaction_whenServiceDoesNotExist() throws Exception {
        var event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "test",
                "test"
        );
        List<Integer> services = List.of(99);

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        ServiceRepository mockServiceRepo = mock(ServiceRepository.class);
        ReservationServiceRepository mockReservationServiceRepo = mock(ReservationServiceRepository.class);

        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(mockServiceRepo);
        when(mockStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepo);

        when(mockCalendarRepo.getID(anyString(), any(), any())).thenReturn(123);
        when(mockServiceRepo.isIdExist(99)).thenReturn(false);

        assertThrows(DataBaseException.class, () -> reservationService.addReservation(event, services));
        verify(mockStorage).beginTransaction();
        verify(mockStorage).rollbackTransaction();
        verify(mockStorage, never()).commitTransaction();
    }

    @Test
    public void ShouldRollbackTransaction_whenAddEventFails() throws Exception {
        var event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "test",
                "test"
        );
        List<Integer> services = List.of();

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        doThrow(new WriteFileException("Erreur simulé"))
                .when(mockCalendarRepo)
                .addEvent(any(), any(), any());

        assertThrows(DataBaseException.class, () -> reservationService.addReservation(event, services));

        verify(mockStorage).beginTransaction();
        verify(mockCalendarRepo).addEvent(any(), any(), any());
        verify(mockStorage).rollbackTransaction();
        verify(mockStorage, never()).commitTransaction();
    }

    @Test
    public void ShouldThrowDataBaseException_WhenReadExceptionOccursInGetServices() throws Exception {
        String[] data = {"2048-11-22", "LC1", "10:00"};

        ReservationBD mockCalendarRepo = mock(ReservationBD.class);
        when(mockStorage.getCalendarRepository()).thenReturn(mockCalendarRepo);
        when(mockCalendarRepo.getID(anyString(), any())).thenThrow(new ReadException("Erreur simulé"));

        assertThrows(DataBaseException.class, () -> reservationService.getServicesForReservation(data));
    }

    @Test
    public void ShouldRollbackTransaction_whenImportOverlaps() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "chevauchement",
                "desc"
        );
        List<Event> events = List.of(event);
        Map<Event, List<String>> servicesMap = Map.of(event, List.of("Micro"));

        RoomRepository roomRepo = mock(RoomRepository.class);
        UserRepository userRepo = mock(UserRepository.class);
        ReservationBD calendarRepo = mock(ReservationBD.class);
        ServiceRepository serviceRepo = mock(ServiceRepository.class);

        when(mockStorage.getRoomRepository()).thenReturn(roomRepo);
        when(mockStorage.getUserRepository()).thenReturn(userRepo);
        when(mockStorage.getCalendarRepository()).thenReturn(calendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(serviceRepo);

        when(roomRepo.existsRoom(any())).thenReturn(true);
        when(userRepo.existsUser(any())).thenReturn(true);
        when(serviceRepo.existLabel(anyString())).thenReturn(true);
        when(calendarRepo.overlaps(any(), any())).thenReturn(true);

        assertThrows(DataBaseException.class, () -> reservationService.importAndAddEventWithServices(events, servicesMap));

        verify(mockStorage).beginTransaction();
        verify(mockStorage).rollbackTransaction();
        verify(mockStorage, never()).commitTransaction();
    }

    @Test
    public void ShouldRollbackTransaction_whenServiceLabelUnknown() throws Exception {
        Event event = new Event(
                new IdRoom("LC1"),
                new Matricule("A123456"),
                LocalDateTime.of(2048, 11, 22, 10, 0),
                LocalDateTime.of(2048, 11, 22, 12, 30),
                "service inconnu",
                "desc"
        );
        List<Event> events = List.of(event);
        Map<Event, List<String>> servicesMap = Map.of(event, List.of("ServiceInconnu"));

        RoomRepository roomRepo = mock(RoomRepository.class);
        UserRepository userRepo = mock(UserRepository.class);
        ReservationBD calendarRepo = mock(ReservationBD.class);
        ServiceRepository serviceRepo = mock(ServiceRepository.class);

        when(mockStorage.getRoomRepository()).thenReturn(roomRepo);
        when(mockStorage.getUserRepository()).thenReturn(userRepo);
        when(mockStorage.getCalendarRepository()).thenReturn(calendarRepo);
        when(mockStorage.getServiceRepository()).thenReturn(serviceRepo);

        when(roomRepo.existsRoom(any())).thenReturn(true);
        when(userRepo.existsUser(any())).thenReturn(true);
        when(serviceRepo.existLabel(anyString())).thenReturn(false);
        when(calendarRepo.overlaps(any(), any())).thenReturn(false);

        assertThrows(DataBaseException.class,
                () -> reservationService.importAndAddEventWithServices(events, servicesMap));

        verify(mockStorage).beginTransaction();
        verify(mockStorage).rollbackTransaction();
        verify(mockStorage, never()).commitTransaction();
    }
}
