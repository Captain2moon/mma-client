package org.helmo.mma.admin.presentations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.viewModel.CalandarView;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.*;

import java.util.*;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private static final Logger LOGGER = LogManager.getLogger();

    private final View mainView;
    private Rooms allRoom;
    private Users allUser;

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
                         CalandarRepository calandarRepository) throws ReadFileException {

        this.mainView = Objects.requireNonNull(mainView);
        Objects.requireNonNull(roomRepository);
        Objects.requireNonNull(userRepository);
        Objects.requireNonNull(calandarRepository);

            createUserRoom(userRepository, roomRepository);
            Set<Event> events = calandarRepository.readRepository();

            allRoom.addToRoom(events);

        CalandarView calandarView = new CalandarView(mainView);
        calandarView.createCalandar();
        mainView.menu();
    }


    private void createUserRoom( UserRepository userRepository, RoomRepository roomRepository) throws ReadFileException {
        Set<Room> roomSet = roomRepository.readFile();
        Set<User> userSet = userRepository.readFile();

        this.allUser = new AllUser(userSet);
        this.allRoom = new AllRoom(roomSet);
    }
}
