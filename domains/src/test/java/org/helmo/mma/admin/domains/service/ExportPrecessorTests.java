package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class ExportPrecessorTests {

    @Mock private ExportContext context;
    @Mock private Rooms rooms;
    @Mock private Users users;
    @Mock private ExportRepository exportRepo;
    @Mock private SqlDataStorage sqlDataStorage;
    @Mock private ReservationBD calendarRepo;
    @Mock private ReservationServiceRepository reservationRepo;
    @Mock private ServiceRepository serviceRepo;

    private ExportProcessor processor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(context.rooms()).thenReturn(rooms);
        when(context.users()).thenReturn(users);
        when(context.exportRepository()).thenReturn(exportRepo);
        when(context.sqlDataStorage()).thenReturn(sqlDataStorage);
        when(sqlDataStorage.getCalendarRepository()).thenReturn(calendarRepo);
        when(sqlDataStorage.getReservationServiceRepository()).thenReturn(reservationRepo);
        when(sqlDataStorage.getServiceRepository()).thenReturn(serviceRepo);

        processor = new ExportProcessor(context);
    }

    @Test
    void should_callExportWithCoorectData_when_ExportData() throws Exception {
        IdRoom idRoom = new IdRoom("LC1");
        LocalDate start = LocalDate.of(2025, 7, 1);
        LocalDate end = LocalDate.of(2025, 7, 10);
        String path = "C:\\Users\\jason\\mma";

        Matricule matricule = new Matricule("Q230182");
        LocalDateTime startTime = LocalDateTime.of(2025, 7, 5, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 7, 5, 12, 0);
        Event event = new Event(idRoom, matricule, startTime, endTime, "c'est un test", "c'est un test");
        List<Event> events = List.of(event);

        User user = mock(User.class);

        when(rooms.getAllEventsInPeriod(idRoom, start, end)).thenReturn(events);
        when(users.getUsers(Set.of(matricule))).thenReturn(Map.of(matricule, user));
        when(calendarRepo.getID("LC1", startTime)).thenReturn(42);
        when(reservationRepo.getServices(42)).thenReturn(List.of(1, 2));
        when(serviceRepo.getLabel(1)).thenReturn("Café");
        when(serviceRepo.getLabel(2)).thenReturn("Projecteur");

        processor.processExport(idRoom, start, end, path);

        ArgumentCaptor<List<Event>> eventCaptor = ArgumentCaptor.forClass(List.class);
        ArgumentCaptor<Map<Matricule, User>> userCaptor = ArgumentCaptor.forClass(Map.class);
        ArgumentCaptor<Map<IdEvent, List<String>>> serviceCaptor = ArgumentCaptor.forClass(Map.class);
        ArgumentCaptor<String> pathCaptor = ArgumentCaptor.forClass(String.class);

        verify(exportRepo).export(eventCaptor.capture(), userCaptor.capture(), serviceCaptor.capture(), pathCaptor.capture());

        assertEquals(events, eventCaptor.getValue());
        assertEquals(user, userCaptor.getValue().get(matricule));
        assertTrue(serviceCaptor.getValue().get(new IdEvent(idRoom, startTime)).containsAll(List.of("Café", "Projecteur")));
        assertEquals(path, pathCaptor.getValue());
    }
}
