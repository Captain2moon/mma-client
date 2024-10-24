package org.helmo.mma.admin.presentations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.presentations.view.model.CalandarView;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
     * Crée le calendrier à partir d'une date
     *
     * @param date la date du calendrier à afficher
     */
    public void createCalandar() {
        CalandarView calandarView = new CalandarView();
        DaySlots workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(16,0));

        List<LocalTime> slots = workingDaySlots.getSlots();
        String[][] calendar = new String[1 + allRoom.getRoomsCount()][1 + slots.size()];
        boolean[][] slotsOccupiedByRoom = new boolean[allRoom.getRoomsCount()][1 + slots.size()];
        List<String> keys = new ArrayList<>();

        mainView.show("Disponibilite du " + date);

        int lig = 0;
        int col = 0;
        for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            keys.add(key.toString());
            for (LocalTime time : slots) {
                slotsOccupiedByRoom[lig][col] = allRoom.isAvailable(LocalDateTime.of(date, time), key);
                ++col;
            }
            ++lig;
        }

        calandarView.createCalendar(calendar, slots, slotsOccupiedByRoom, keys);
        mainView.showCalandare(calandarView);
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


}
