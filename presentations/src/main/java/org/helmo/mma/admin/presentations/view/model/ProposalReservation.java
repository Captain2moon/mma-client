package org.helmo.mma.admin.presentations.view.model;

import java.util.List;

/**
 * Represents a formatted table of reservation proposals for display purposes.
 * <p>
 * The {@code ProposalReservation} class generates and stores a tabular string representation
 * of reservations. It provides methods to format and retrieve the table data.
 * </p>
 */
public class ProposalReservation {
    private String formatTable;

    /**
     * Formats a list of reservation data into a tabular string representation.
     * <p>
     * Each row in the table contains details about a reservation, including the room name,
     * date, start time, and end time. The table is formatted with consistent column widths
     * for readability.
     * </p>
     *
     * @param reservations a list of string arrays, where each array represents a reservation
     *                     with the following elements:
     *                     <ul>
     *                         <li>Room name (index 0)</li>
     *                         <li>Date (index 1)</li>
     *                         <li>Start time (index 2)</li>
     *                         <li>End time (index 3)</li>
     *                     </ul>
     */
    public void displayStringArrayList(List<String[]> reservations) {
        StringBuilder builder = new StringBuilder();

        builder.append("| Salle    | Date           | Heure de debut | Heure de fin   |\n");
        builder.append("|----------|----------------|----------------|----------------|\n");

        for (String[] reservation : reservations) {
            String roomName = reservation[0];
            String date = reservation[1];
            String startTime = reservation[2];
            String endTime = reservation[3];

            builder.append(String.format("| %-8s | %-14s | %-14s | %-14s |\n", roomName, date, startTime, endTime));
        }

        formatTable = builder.toString();
    }

    /**
     * Retrieves the formatted reservation table.
     *
     * @return the formatted table as a string.
     */
    public String getFormattedTable() {
        return formatTable;
    }
}
