package org.helmo.mma.admin.presentations.view.model;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.DaySlots;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.domains.service.WorkingDaySlots;
import org.helmo.mma.admin.presentations.view.View;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;

/**
 * Crée le calendrier qui sera afficher par la vue
 *
 * @author Jason Engels
 * @version 1.0
 */
public class CalandarView {
    private final View mainView;
    private final Rooms allRoom;

    /**
     * Inisialise le calandarView
     *
     * @param mainView la view qui affichera le calendrier
     * @param allRoom l'ensemble des salles
     */
    public CalandarView(View mainView, Rooms allRoom) {
        this.mainView = mainView;
        this.allRoom = allRoom;
    }

    /**
     * Crée le calendrier à partir d'une date
     *
     * @param date la date du calendrier à afficher
     */
    public void createCalandar(LocalDate date) {
        DaySlots workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(16,0));

        List<LocalTime> slots = workingDaySlots.getSlots();
        String[][] calandar = new String[1 + allRoom.getRoomsCount()][1 + slots.size()];

        mainView.show("Disponibilite du " + date);

        createEnteteCalandar(calandar, slots);
        createCorpCalandar(calandar, slots, date);
        mainView.showCalandare(calandar);
    }



    private void createCorpCalandar(String[][] calandar, List<LocalTime> slots, LocalDate date) {
        int salle = 1;
        ;
        for (Iterator<IdRoom> it = allRoom.getKeys(); it.hasNext(); ) {
            IdRoom key = it.next();
            calandar[salle][0] = "|  " + allRoom.getRoom(key).getIdString() + "  ";
            int slot = 1;
            for (LocalTime time : slots) {
                calandar[salle][slot] = String.format("| %s ",
                        allRoom.isAvailable(LocalDateTime.of(date, time), key) ? "   " : " X ");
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
