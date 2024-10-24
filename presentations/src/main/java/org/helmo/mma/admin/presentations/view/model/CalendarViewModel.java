package org.helmo.mma.admin.presentations.view.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * Crée le calendrier qui sera afficher par la vue
 *
 * @author Jason Engels
 * @version 1.0
 */
public class CalendarViewModel {
    private String[][] calendar;

    public void createCalendar(List<LocalTime> slots, String[][] slotOccupied, List<String> idRoom ) {
        this.calendar = new String[1 + idRoom.size()][1 + slots.size()];
        createCorpCalandar(slotOccupied, idRoom);
        createEnteteCalandar(slots);
    }

    public String[][] getCalendar() {
        return Arrays.copyOf(calendar, calendar.length);
    }

    private void createCorpCalandar(String[][] slotOccupied, List<String> idRoom) {
        for (int salle = 1 ; salle < idRoom.size() + 1; salle++) {
            calendar[salle][0] = String.format("|  " + idRoom.get(salle - 1) + "  ");
            if (calendar[0].length - 1 >= 0) {
                System.arraycopy(slotOccupied[salle - 1], 0, calendar[salle], 1, calendar[0].length - 1);
            }
        }
    }

    private void createEnteteCalandar(List<LocalTime> slots) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH");
        calendar[0][0] = "| salle ";
        int slot = 1;
        for (LocalTime time : slots) {
            calendar[0][slot] = time.getMinute() == 0 ? "| " + time.format(formatter) + "h " : "|     ";

            ++slot;
        }
    }
}
