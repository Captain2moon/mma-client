package org.helmo.mma.admin.presentations.viewModel;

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

public class CalandarView {
    private final View mainView;
    private final Rooms allRoom;

    public CalandarView(View mainView, Rooms allRoom, Rooms allRoom1) {
        this.mainView = mainView;
        this.allRoom = allRoom1;
    }

    public void createCalandar() {
        DaySlots workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(16,0));

        List<LocalTime> slots = workingDaySlots.getSlots();
        String[][] calandar = new String[1 + allRoom.getRoomsCount()][1 + slots.size()];

        LocalDate date = LocalDate.now();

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
                        allRoom.isAvailable(LocalDateTime.of(date, time), key) ? "   " : " ❌ ");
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
