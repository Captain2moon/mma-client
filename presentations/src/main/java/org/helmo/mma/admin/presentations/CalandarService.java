package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.service.DaySlots;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.domains.service.WorkingDaySlots;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.presentations.view.model.CalendarViewModel;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service qui gére la création du calendrier et demande à la vui de l'afficher
 */
public class CalandarService {
    /**
     * Crée le calendrier à afficher
     *
     * @param mainView la view principal
     * @param date la date du calendrier à afficher
     * @param allRoom l'ensemble de piece
     */
    public final void createCalandar(View mainView, LocalDate date, Rooms allRoom) {
        CalendarViewModel calandarView = new CalendarViewModel();
        List<String> keys = new ArrayList<>();
        DaySlots workingDaySlots = new WorkingDaySlots();
        workingDaySlots.createSlots(LocalTime.of(8,0), LocalTime.of(17,0));

        List<LocalTime> slots = workingDaySlots.getSlots();

        mainView.show("\nDisponibilite du " + date);
        mainView.show("");

        String[][] slotOccupied = allRoom.initSlotsCalendar(slots, keys, date);

        calandarView.createCalendar(slots, slotOccupied, keys);
        mainView.showCalandare(calandarView);
        mainView.menu();
    }
}
