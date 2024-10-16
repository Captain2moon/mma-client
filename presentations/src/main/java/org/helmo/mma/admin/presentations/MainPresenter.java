package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.service.AllUser;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.util.Objects;
import java.util.Set;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private final View mainView;

    /**
     * Crée le présenter en lisant les dépôt room et user. Et inisialise les utilisateur
     * et les room
     *
     * @param mainView la view principale de l'affichage
     * @param roomRepository le dépot des room
     * @param userRepository dépot des users
     */
    public MainPresenter(View mainView, RoomRepository roomRepository, UserRepository userRepository) {
        this.mainView = Objects.requireNonNull(mainView);
        Objects.requireNonNull(roomRepository);
        Objects.requireNonNull(userRepository);

        createUserRoom(mainView, roomRepository, userRepository);
    }

    private static void createUserRoom(View mainView, RoomRepository roomRepository, UserRepository userRepository) {
        try {
            Set<Room> roomSet = roomRepository.readFile();
            Set<User> userSet = userRepository.readFile();

            AllUser allUser = new AllUser(userSet);
        } catch (ReadFileException e) {
            mainView.show(e.getMessage());
        }
    }
}
