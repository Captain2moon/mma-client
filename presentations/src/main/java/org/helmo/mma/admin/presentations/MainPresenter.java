package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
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
    private final View mainView;
    private Rooms allRoom;
    private Users allUser;
    private LocalDate date;

    /**
     * Crée le présenter en lisant les dépôt room et user. Et inisialise les utilisateur
     * et les room
     *
     * @param mainView la view principale de l'affichage
     * @param roomRepository le dépot des room
     * @param userRepository dépot des users
     */
    public MainPresenter(View mainView,
                         RoomRepository roomRepository, UserRepository userRepository,
                         calendarRepository calandarRepository) throws ReadFileException {

        this.mainView = Objects.requireNonNull(mainView);
        Objects.requireNonNull(roomRepository);
        Objects.requireNonNull(userRepository);
        Objects.requireNonNull(calandarRepository);

        createUserRoom(userRepository, roomRepository);
        Set<Event> events = calandarRepository.readRepository();
        allRoom.addToRoom(events);

        this.date = LocalDate.now();
        calendarMenu();
    }

    /**
     * Vérifie que le choix de l'utilisateur est correct
     *
     * @param choix le choix de l'utilisateur
     * @return true si le choix est égal à une valeur autorisé
     */
    public boolean isChoiseRigh(int choix) {
        return choix == 1 || choix == 2;
    }

    /**
     * Gére le menu en fonction du choix de l'utilisateur
     *
     * @param choix le choix de l'utilisateur
     */
    public void gestionMenu(int choix) {
        if (choix == 1) {
            this.date = date.plusDays(1);
            calendarMenu();
        }
    }


    /**
     * Crée le calendrier et affiche le menu
     */
    private void calendarMenu() {
        CalandarView calandarView = new CalandarView(mainView, allRoom);
        calandarView.createCalandar(this.date);
        mainView.menu(this);
    }


    private void createUserRoom( UserRepository userRepository, RoomRepository roomRepository) throws ReadFileException {
        Set<Room> roomSet = roomRepository.readFile();
        Set<User> userSet = userRepository.readFile();

        this.allUser = new AllUser(userSet);
        this.allRoom = new AllRoom(roomSet);
    }
}
