package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.menu.*;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.*;

import java.time.LocalDate;
import java.util.*;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private final View mainView;
    private final CalendarRepository calendarRepository;

    private final ExportRepository exportRepository;
    private final ReservationService reservationService;
    private final Map<Integer, MenuAction> menuActions = new HashMap<>();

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
    public MainPresenter(View mainView, RoomRepository roomRepository, UserRepository userRepository, ExportRepository exportRepository,
                         CalendarRepository calandarRepository, SqlDataStorage dataStorage) throws ReadException {

        this.mainView = Objects.requireNonNull(mainView);
        this.calendarRepository = Objects.requireNonNull(calandarRepository);
        this.exportRepository = Objects.requireNonNull(exportRepository);
        Objects.requireNonNull(roomRepository);
        Objects.requireNonNull(userRepository);

        createUserRoom(userRepository, roomRepository);
        Set<Event> events = calandarRepository.read();
        List<String> service = dataStorage == null ? Collections.emptyList() : dataStorage.getServiceRepository().readAll();


        allRoom.initEventToRoom(events);

        this.date = LocalDate.now();
        reservationService = new ReservationService(mainView, allRoom, allUser, dataStorage);
        initMenu(service, dataStorage);
        onEnter();
    }

    /**
     * Vérifie que le choix de l'utilisateur est correct
     *
     * @param choix le choix de l'utilisateur
     * @return true si le choix est égal à une valeur autorisé
     */
    public boolean isChoiseRigh(int choix) {
        return choix >= 1 && choix <= 6;
    }

    public void setDate(LocalDate date) {
        this.date = Objects.requireNonNull(date);
    }

    /**
     * Gére le menu en fonction du choix de l'utilisateur
     *
     * @param choix le choix de l'utilisateur
     */
    public void gestionMenu(int choix){
        try{
            MenuAction action = menuActions.get(choix);
            if (action != null) {
                action.execute();
            }  else {
                throw new IllegalStateException("Unexpected value: " + choix);
            }
        } catch (DataBaseException e) {
            mainView.show(e.getMessage());
        }

    }

    /**
     * Vérifie si lex matricule exist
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
     * Demande au service de crée le calendrier pour la date mentionné
     */
    public final void createCalandar() {
        CalandarService calandarService = new CalandarService();

        calandarService.createCalandar(mainView, date, allRoom);
    }

    private void createUserRoom(UserRepository userRepository, RoomRepository roomRepository) throws ReadException {
        Set<Room> roomSet = roomRepository.read();
        Set<User> userSet = userRepository.read();

        this.allUser = new AllUser(userSet);
        this.allRoom = new AllRoom(roomSet);
    }

    private void onEnter() {
        mainView.setPresenter(this);
        createCalandar();
    }


    private void initMenu(List<String> service, SqlDataStorage dataStorage) throws ReadException {
        menuActions.put(1, new ChooseDateAction(this, mainView));
        menuActions.put(2, new ReservationAction(reservationService, calendarRepository, service,  this));
        menuActions.put(3, new SearchReservationAction(reservationService, this));
        menuActions.put(4, new SearchReservationPotentielAction(reservationService, this));
        menuActions.put(5, new ExportAction(this, mainView, allRoom, allUser, dataStorage, exportRepository));
        menuActions.put(6, new ExitAction(mainView));
    }


}
