package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.AllRoom;
import org.helmo.mma.admin.domains.service.AllUser;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private final View mainView;
    private AllRoom allRoom;
    private AllUser allUser;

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

    private void createUserRoom(View mainView, RoomRepository roomRepository, UserRepository userRepository) {
        try {
            Set<Room> roomSet = roomRepository.readFile();
            Set<User> userSet = userRepository.readFile();

            this.allUser = new AllUser(userSet);
            this.allRoom = new AllRoom(roomSet);
        } catch (ReadFileException e) {
            mainView.show(e.getMessage());
        }
    }

    public void createCalandar() {
        String[] calandar = new String[1 + allRoom.getRoomsCount()];
        mainView.show("Disponibilite du " + LocalDate.now());
        int i = 1;

        calandar[0] = "| Salle | 08h |     | 09h |     | 10h |     | 11h |     | 12h |     | 13h |     | 14h |     | 15h |     | 16h |     |";
        for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            calandar[i] = String.format(
                    "|  %s  |     |     |     |     |     |     |     |     |     |     |     |     |     |     |     |     |     |     |",
                    allRoom.getRoom(key).getIdString());
            i++;
        }
        mainView.showCalandare(calandar);
    }
}
