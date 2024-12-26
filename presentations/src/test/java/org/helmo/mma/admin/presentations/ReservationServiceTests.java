package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.domains.service.Users;
import org.helmo.mma.admin.presentations.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.Mockito.*;

public class ReservationServiceTests {
    @Mock
    private View mainView;

    @Mock
    private SqlDataStorage dataStorage;

    @Mock
    private Rooms allRoom;

    @Mock
    private Users allUser;

    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        reservationService = new ReservationService(mainView, allRoom, allUser, dataStorage);
    }

    @Test
    void ShouldDisplayEventWithService() throws Exception {
        // Mocking input data from the view
        String[] mockInput = {
                LocalDate.now().toString(),
                "LC1",
                LocalTime.now().toString(),
        };
        when(mainView.encoderReservationRecherche()).thenReturn(mockInput);

        // Mocking the service method to return some mock data
        org.helmo.mma.admin.domains.service.ReservationService mockDomainService = mock(org.helmo.mma.admin.domains.service.ReservationService.class);
        when(mockDomainService.getServicesForReservation(mockInput)).thenReturn(List.of("Service1", "Service2"));
        ReservationBD mockCalendarRepository = mock(ReservationBD.class);
        when(dataStorage.getCalendarRepository()).thenReturn(mockCalendarRepository);
        // Mock des dépendances
        ReservationServiceRepository mockReservationServiceRepository = mock(ReservationServiceRepository.class);
        when(dataStorage.getReservationServiceRepository()).thenReturn(mockReservationServiceRepository);

        // Mock ServiceRepository
        ServiceRepository mockServiceRepository = mock(ServiceRepository.class);
        when(dataStorage.getServiceRepository()).thenReturn(mockServiceRepository);

        // Configurez le comportement du mock pour getLabel
        when(mockServiceRepository.getLabel(1)).thenReturn("Service1");
        when(mockServiceRepository.getLabel(2)).thenReturn("Service2");

        // Configurez le mockReservationServiceRepository pour renvoyer des services
        when(mockReservationServiceRepository.getServices(anyInt())).thenReturn(List.of(1, 2));

        // Act
        reservationService.searchReservation();

        // Verify that the interactions happened as expected
        verify(mainView).encoderReservationRecherche();
        verify(allRoom).getEvent(mockInput, allUser, List.of("Service1", "Service2"));
        verify(mainView).show(allRoom.getEvent(mockInput, allUser, List.of("Service1", "Service2")));
    }

    @Test
    void ShouldDisplayEventWithoutService() throws Exception {
        // Mocking input data from the view
        String[] mockInput = {
                LocalDate.now().toString(),
                "LC1",
                LocalTime.now().toString(),
        };
        when(mainView.encoderReservationRecherche()).thenReturn(mockInput);

        // Crée une nouvelle instance avec dataStorage = null
        reservationService = new ReservationService(mainView, allRoom, allUser, null);

        // Act
        reservationService.searchReservation();

        // Verify that the interactions happened as expected
        verify(mainView).encoderReservationRecherche();
        verify(allRoom).getEvent(mockInput, allUser, List.of());
        verify(mainView).show(allRoom.getEvent(mockInput, allUser, List.of()));
    }
}
