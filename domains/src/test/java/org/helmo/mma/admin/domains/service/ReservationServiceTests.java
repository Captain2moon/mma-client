package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
}
