package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.ServiceRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.presentations.view.model.ProposalReservation;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service qui gére les réservation et leur requête
 */
public class ReservationService {
    private final View mainView;
    private final Rooms allRoom;
    private final Users allUser;
    private final SqlDataStorage dataStorage;

    /**
     * Inisialise la classe
     * @param mainView la view principal
     * @param allRoom l'ensemble des piéces
     * @param allUsers l'ensemble des utilisateurs
     */
    public ReservationService(View mainView, Rooms allRoom, Users allUsers, SqlDataStorage dataStorage) {
        this.mainView = mainView;
        this.allRoom = allRoom;
        this.allUser = allUsers;
        this.dataStorage = dataStorage;
    }

    /**
     * Encode un réservation
     *
     * @param calendarRepository le systéme de sauvegarde des donnée
     * @param presenter le présenteur principal
     * @throws IllegalArgumentException lancé si un donné est incorrect
     * @throws IllegalTimeException lancé si une erreur est détecter au niveau des heures
     */
    public void encoderReservation(CalendarRepository calendarRepository, MainPresenter presenter,
                                   List<String> services) {
        try {
            List<String> numByService = new ArrayList<>();
            int i = 1;
            for (var service : services) {
                numByService.add(i + ". " + service);
                ++i;
            }

            String[] dataReservation = mainView.book(numByService);
            Request requestReservation = new ReservationRequest(dataReservation);
            String message = requestReservation.encodeReservation(dataReservation, allRoom, allUser, calendarRepository, dataStorage);

            mainView.show(message);
        }  catch (IllegalTimeException | IllegalArgumentException | WriteFileException | DataBaseException e) {
            mainView.show(e.getMessage());
        } finally {
            presenter.createCalandar();
        }
    }

    /**
     * Recherche une réservation
     */
    public void searchReservation() throws DataBaseException {
        String[] data = mainView.encoderReservationRecherche();
        org.helmo.mma.admin.domains.service.ReservationService reservationService =
                new org.helmo.mma.admin.domains.service.ReservationService(dataStorage);

        List<String> services = dataStorage == null ?
                Collections.emptyList() : reservationService.getServicesForReservation(data);

        mainView.show(allRoom.getEvent(data, allUser, services));
    }

    /**
     * Lance un réquete de recherche de potentiel reservation
     */
    public void searchPotentialReservation() {
        String[] data =  mainView.encodeDatePotentialReservation();
        RequestSearch reservationSearch = new ReservationSearchRequest(allRoom);
        List<String[]> reservation = reservationSearch.findAvailableRooms(data);

        ProposalReservation tableurReservation = new ProposalReservation();
        tableurReservation.displayStringArrayList(reservation);

        mainView.showTableurReservation(tableurReservation);
    }

}
