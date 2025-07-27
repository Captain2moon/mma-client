package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.domains.service.Request;
import org.helmo.mma.admin.presentations.view.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MainPresenterTest {
    @Mock
    private View mockView;
    @Mock
    private CalendarRepository mockCalendarRepository;
    @Mock
    private RoomRepository mockRoomRepository;
    @Mock
    private UserRepository mockUserRepository;

    @Mock
    private ServiceRepository mockServiceRepository;
    @Mock
    private SqlDataStorage mockSqlDataStorage;
    @Mock
    private ExportRepository mockExport;

    @Mock
    private ImportRepository mockImport;
    MainPresenter presenter;

    @BeforeEach
    public void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);

        when(mockRoomRepository.read()).thenReturn(Set.of(
                new Room(new IdRoom("LC1"), "Learning Center 1", 20)
        ));
        when(mockUserRepository.read()).thenReturn(Set.of(
                new User(new Matricule("A123456"), new Email("j.engels@helmo.be"), "Jason Engels")
        ));
        when(mockCalendarRepository.read()).thenReturn(Collections.emptySet());

        when(mockSqlDataStorage.getServiceRepository()).thenReturn(mockServiceRepository);

        PresenterContext context = new PresenterContext(
                mockRoomRepository,
                mockUserRepository,
                mockCalendarRepository,
                mockExport,
                mockImport
        );

        this.presenter = new MainPresenter(
                mockView,context, mockSqlDataStorage);
    }

    @Test
    void givenChoixBetweenOneAndThree_whenCallIsChoixRight_thenReturnTrue() throws Exception {
        int choix = 2;

        boolean result = presenter.isChoiseRigh(choix);

        assertTrue(result);
    }

    @Test
    void givenChoixEgal1_whenCallGestionMenu_ThenAddTheAfterDay() throws Exception {
        int choix = 1;
        String mockDate = "2023-10-24";
        when(mockView.choixDate()).thenReturn(mockDate);

        presenter.gestionMenu(choix);

        verify(mockView, times(1)).choixDate();
    }

    @Test
    void givenChoixEgal2_whenCallGestionMenu_ThenAddEvent() throws Exception {
        int choix = 2;
        String[] mockReservationData = {
                "LC1",
                "A123456",
                LocalDateTime.now().plusHours(1).toString(),
                LocalDateTime.now().plusHours(2).toString(),
                "c'est un test",
                "4"
        };

        when(mockView.book(anyList())).thenReturn(mockReservationData);

        presenter.gestionMenu(choix);

        verify(mockView, times(1)).book(anyList());
        verify(mockView, times(5)).show(anyString());
    }

    @Test
    void givenChoixEgal4_whenCallGestionMenu_thenSearchPotentialoReservation() throws Exception {
        int choix = 4;
        String[] mockReservationData = {
                "2024-10-28",
                "16",
                "6"
        };
        when(mockView.encodeDatePotentialReservation()).thenReturn(mockReservationData);

        presenter.gestionMenu(choix);

        verify(mockView, times(4)).show(anyString());
    }

    @Test
    void givenChoixEgal6_whenCallGestionMenu_thenExit() throws Exception {
        int choix = 7;

        presenter.gestionMenu(choix);

        verify(mockView, times(3)).show(anyString());
    }

    @Test
    void givenExistMatricule_whenCallExistMatricule_thenReturnTrue() throws Exception {
        String matricule = "A123456";

        boolean result = presenter.existMatricule(matricule);

        assertTrue(result);
    }

    @Test
    void givenExistIdRoom_whenCallExistIdRoom_thenReturnTrue() throws Exception {
        String matricule = "LC1";

        boolean result = presenter.existIdRoom(matricule);

        assertTrue(result);
    }

    // Test incorrect

    @Test
    void givenChoix7_whenCallIsChoiceRight_thenReturnFalse() throws Exception {
        int choix = 8;

        boolean result = presenter.isChoiseRigh(choix);

        assertFalse(result);
    }

    @Test
    void givenChoix0_whenCallIsChoiceRight_thenReturnFalse() throws Exception {
        int choix = 0;

        boolean result = presenter.isChoiseRigh(choix);

        assertFalse(result);
    }
}
