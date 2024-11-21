package org.helmo.mma.admin.presentations.view.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * Represents a calendar model for displaying time slots and room schedules in the view.
 * <p>
 * The {@code CalendarViewModel} is responsible for generating a calendar-like data structure
 * that includes rooms and their occupied time slots. It provides methods to create and retrieve
 * this data structure, which is formatted as a 2D array of strings.
 * </p>
 *
 * @author Jason Engels
 * @version 1.0
 */
public class CalendarViewModel {
    private String[][] calendar;

    /**
     * Creates the calendar structure with the provided time slots, occupancy data, and room identifiers.
     * <p>
     * The calendar is formatted as a 2D string array, where rows represent rooms and columns represent time slots.
     * The first row contains the time slot headers, and the first column contains room identifiers.
     * </p>
     *
     * @param slots the list of {@code LocalTime} objects representing time slots.
     * @param slotOccupied a 2D array indicating which time slots are occupied for each room.
     * @param idRoom the list of room identifiers.
     */
    public void createCalendar(List<LocalTime> slots, String[][] slotOccupied, List<String> idRoom ) {
        this.calendar = new String[1 + idRoom.size()][1 + slots.size()];
        createCorpCalandar(slotOccupied, idRoom);
        createEnteteCalandar(slots);
    }

    /**
     * Retrieves the calendar data.
     * <p>
     * The returned calendar is a copy of the internal data to preserve encapsulation.
     * </p>
     *
     * @return a 2D string array representing the calendar structure.
     */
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
