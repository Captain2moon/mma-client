package org.helmo.mma.admin.presentations.view.model;

import java.util.List;

public class ProposalReservation {
    private String formatTable;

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

    public String getFormattedTable() {
        return formatTable;
    }
}
