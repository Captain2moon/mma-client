package org.helmo.mma.admin.presentations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.AllRoom;
import org.helmo.mma.admin.domains.service.AllUser;
import org.helmo.mma.admin.domains.service.WorkingDaySlots;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;

import java.security.Key;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Classe qui s'occupe de la gestion des demandes de l'utilisateur, en demandant d'afficher qqch
 * ou faire une demande de réservation
 */
public class MainPresenter {
    private static final Logger LOGGER = LogManager.getLogger();

    private final View mainView;
    private AllRoom allRoom;
    private AllUser allUser;
    private final WorkingDaySlots workingDaySlots;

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

        this.workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(16,0));
        createCalandar();
    }


    public void createCalandar() {
        List<LocalTime> slots = workingDaySlots.getSlots();
        String[][] calandar = new String[1 + allRoom.getRoomsCount()][1 + slots.size()];

        mainView.show("Disponibilite du " + LocalDate.now());

        createEnteteCalandar(calandar, slots);
        createCorpCalandar(calandar, slots);
        mainView.showCalandare(calandar);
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

    private void createCorpCalandar(String[][] calandar, List<LocalTime> slots) {
        int salle = 1;
        ;
        for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            calandar[salle][0] = "|  " + allRoom.getRoom(key).getIdString() + "  ";
            int slot = 1;
            for (LocalTime time : slots) {
                calandar[salle][slot] = "|     ";
                ++slot;
            }
            ++salle;
        }
    }

    private void createEnteteCalandar(String[][] calandar, List<LocalTime> slots) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH");
        calandar[0][0] = "| salle ";
        int slot = 1;
        for (LocalTime time : slots) {
            calandar[0][slot] = time.getMinute() == 0 ? "| " + time.format(formatter) + "h " : "|     ";

            ++slot;
        }
    }
}
