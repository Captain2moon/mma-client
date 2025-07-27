package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.service.ExportService;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.domains.service.Users;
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
    private static final int FIRST_ACTION = 1;
    private static final int LAST_ACTION = 7;
    private final View mainView;
    private final ReservationService reservationService;

    private final PresenterContext context;
    private final Map<Integer, MenuAction> menuActions = new HashMap<>();
    private final Rooms allRoom;
    private final Users allUser;

    private LocalDate date;


    /**
     * Crée le présenter en lisant les dépôt room et user. Et inisialise les utilisateur
     * et les room
     *
     * @param mainView       la view principale de l'affichage
     */
    public MainPresenter(View mainView, PresenterContext context, SqlDataStorage dataStorage) throws ReadException {
        this.mainView = Objects.requireNonNull(mainView);
        this.context = context;

        PresenterInitializer initializer = new PresenterInitializer();
        CalendarRepository calendarRepository = context.calendarRepository();

        Set<Event> events = calendarRepository.read();
        List<String> service = dataStorage == null ? Collections.emptyList() : dataStorage.getServiceRepository().readAll();

        this.allRoom = initializer.initRooms(context.roomRepository(), events);
        this.allUser = initializer.initUsers(context.userRepository());

        this.date = LocalDate.now();

        reservationService = initializer.buildReservationService(mainView, allRoom, allUser, dataStorage);
        ExportService processor = initializer.buildExportService(allRoom, allUser, dataStorage, context.exportRepository());

        initMenu(service, processor, dataStorage);
        onEnter();
    }

    /**
     * Vérifie que le choix de l'utilisateur est correct
     *
     * @param choix le choix de l'utilisateur
     * @return true si le choix est égal à une valeur autorisé
     */
    public boolean isChoiseRigh(int choix) {
        return choix >= FIRST_ACTION && choix <= LAST_ACTION;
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

    private void onEnter() {
        mainView.setPresenter(this);
        createCalandar();
    }


    private void initMenu(List<String> service, ExportService processor, SqlDataStorage storage) throws ReadException {
        menuActions.put(FIRST_ACTION, new ChooseDateAction(this, mainView));
        menuActions.put(2, new ReservationAction(reservationService, context.calendarRepository(), service,  this));
        menuActions.put(3, new SearchReservationAction(reservationService, this));
        menuActions.put(4, new SearchReservationPotentielAction(reservationService, this));
        menuActions.put(5, new ExportAction(this, mainView, processor));
        menuActions.put(6, new ImportAction(this, mainView, context.importRepository(), storage, allRoom));
        menuActions.put(LAST_ACTION, new ExitAction(mainView));
    }


}
