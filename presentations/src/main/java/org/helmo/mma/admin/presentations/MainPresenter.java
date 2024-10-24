package org.helmo.mma.admin.presentations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.FormatException;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.view.model.CalandarView;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.*;

import java.time.LocalDate;
import java.util.*;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private static final Logger LOGGER = LogManager.getLogger();

    private final View mainView;
    private final CalendarRepository calendarRepository;

    private LocalDate date;
    private Rooms allRoom;
    private Users allUser;


    /**
     * Crée le présenter en lisant les dépôt room et user. Et inisialise les utilisateur
     * et les room
     *
     * @param mainView       la view principale de l'affichage
     * @param roomRepository le dépot des room
     * @param userRepository dépot des users
     */
    public MainPresenter(View mainView, RoomRepository roomRepository, UserRepository userRepository,
                         CalendarRepository calandarRepository) throws ReadFileException {

        this.mainView = Objects.requireNonNull(mainView);
        Objects.requireNonNull(roomRepository);
        Objects.requireNonNull(userRepository);
        this.calendarRepository = Objects.requireNonNull(calandarRepository);

        createUserRoom(userRepository, roomRepository);
        Set<Event> events = calandarRepository.readRepository();
        allRoom.initEventToRoom(events);

        this.date = LocalDate.now();
        onEnter();
    }

    /**
     * Vérifie que le choix de l'utilisateur est correct
     *
     * @param choix le choix de l'utilisateur
     * @return true si le choix est égal à une valeur autorisé
     */
    public boolean isChoiseRigh(int choix) {
        return choix >= 1 && choix <= 3;
    }

    /**
     * Gére le menu en fonction du choix de l'utilisateur
     *
     * @param choix le choix de l'utilisateur
     */
    public void gestionMenu(int choix) {
        switch (choix) {
            case 1 -> {
                this.date = LocalDate.parse(mainView.choixDate());
                calendarMenu();
            }
            case 2 -> {
                encoderReservation();
            }
            case 3 -> exit();
            default -> throw new IllegalStateException("Unexpected value: " + choix);
        }
    }

    /**
     * Encode une reservation
     */
    public void encoderReservation() {
        try {
            String[] dataReservation = mainView.book();
            Reservation reservation = new Reservation(dataReservation);
            Request requestReservation = new ReservationRequest(dataReservation);
            if (requestReservation.canBook(reservation, allRoom)) {
                Event event = new Event(reservation);
                allRoom.addEventToRoom(event, reservation.idRoom());
                List<String> dataUser = allUser.dataUser(event.matricule());
                calendarRepository.addEvent(event, dataUser.getFirst(), dataUser.getLast());

                mainView.show(
                        """
                        
                        Réservation encodée
                        Tableau a jour
                        Calendar.ics a jour
                        2
                        
                        """);
            }
        } catch (IllegalArgumentException | IllegalTimeException e) {
            mainView.show(e.getMessage());
        } finally {
            calendarMenu();
        }

    }

    /**
     * Vérifie si le matricule exist
     *
     * @param matricule le matricule de l'utilisateu
     * @return true si le matricule existe
     */
    public boolean existMatricule(String matricule) {
        return allUser.isKey(matricule);
    }

    /**
     * Vérifie si l'id exist
     *
     * @return true si le matricule existe
     */
    public boolean existIdRoom(String idRoom) {
        return allRoom.isKey(idRoom);
    }

    /**
     * Crée le calendrier et affiche le menu
     */
    private void calendarMenu() {
        CalandarView calandarView = new CalandarView(mainView, allRoom);
        calandarView.createCalandar(this.date);
        mainView.menu();
    }


    private void createUserRoom(UserRepository userRepository, RoomRepository roomRepository) throws ReadFileException {
        Set<Room> roomSet = roomRepository.readFile();
        Set<User> userSet = userRepository.readFile();

        this.allUser = new AllUser(userSet);
        this.allRoom = new AllRoom(roomSet);
    }

    private void exit() {
        mainView.show("En revoir");
    }

    private void onEnter() {
        mainView.setPresenter(this);
        calendarMenu();
    }


}
