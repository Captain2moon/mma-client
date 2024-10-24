package org.helmo.mma.admin.presentations.view.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * Crée le calendrier qui sera afficher par la vue
 *
 * @author Jason Engels
 * @version 1.0
 */
public class CalandarView {
    private static final Logger LOGGER = LogManager.getLogger();

    private String[][] calandar;

    public void createCalendar(String[][] calendar, List<LocalTime> slots, boolean[][] slotOccupied, List<String> idRoom ) {
        this.calandar = calendar;
        createCorpCalandar(slotOccupied, idRoom);
        createEnteteCalandar(slots);
    }

    public String[][] getCalandar() {
        return Arrays.copyOf(calandar, calandar.length);
    }

    private void createCorpCalandar(boolean[][] slotOccupied, List<String> idRoom) {
        LOGGER.debug(idRoom.toString());

        for (int salle = 1; salle <= idRoom.size(); salle++) {
            for (boolean occupy : slotOccupied[salle]) {
                calandar[salle][0] = "|  " + idRoom.get(salle - 1) + "  ";
                for (int slot = 1 ; slot < calandar[salle].length; slot++) {
                    calandar[salle][slot] = String.format("| %s ", occupy ? "   " : " X ");
                }
            }
        }

    }

    private void createEnteteCalandar(List<LocalTime> slots) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH");
        calandar[0][0] = "| salle ";
        int slot = 1;
        for (LocalTime time : slots) {
            calandar[0][slot] = time.getMinute() == 0 ? "| " + time.format(formatter) + "h " : "|     ";

            ++slot;
        }
    }
}
