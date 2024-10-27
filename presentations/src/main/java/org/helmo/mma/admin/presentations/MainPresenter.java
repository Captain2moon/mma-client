package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.presentations.view.model.CalendarViewModel;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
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
        return choix >= 1 && choix <= 4;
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
                createCalandar();
            }
            case 2 -> {
                encoderReservation();
            }
            case 3 -> {
                searchReservation();
                createCalandar();
            }
            case 4 -> exit();
            default -> throw new IllegalStateException("Unexpected value: " + choix);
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

    private void searchReservation() {
        String[] data = mainView.encoderReservationRecherche();

        mainView.show(allRoom.getEvent(data, allUser));
    }


    private void createCalandar() {
        CalendarViewModel calandarView = new CalendarViewModel();
        List<String> keys = new ArrayList<>();
        DaySlots workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(17,0));

        List<LocalTime> slots = workingDaySlots.getSlots();

        mainView.show("Disponibilite du " + date);

        String[][] slotOccupied = allRoom.initSlotsCalendar(slots, keys, date);

        calandarView.createCalendar(slots, slotOccupied, keys);
        mainView.showCalandare(calandarView);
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
        createCalandar();
    }


    private void encoderReservation() {
        try {
            String[] dataReservation = mainView.book();
            Request requestReservation = new ReservationRequest(dataReservation);
            String message = requestReservation.encodeReservation(dataReservation, allRoom, allUser, calendarRepository);

            mainView.show(message);
        } catch (IllegalArgumentException | IllegalTimeException e) {
            mainView.show(e.getMessage());
        } finally {
            createCalandar();
        }

    }


}
