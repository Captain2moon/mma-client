package org.helmo.mma.admin.presentations.menu;

import com.sun.tools.javac.Main;
import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;
import org.helmo.mma.admin.presentations.view.View;

public class ReservationAction implements MenuAction {
    private final ReservationService reservationService;
    private final CalendarRepository calendarRepository;
    private final MainPresenter mainPresenter;
    private final View mainView;

    public ReservationAction(ReservationService reservation, CalendarRepository calendarRepository, MainPresenter mainPresenter, View mainView) {
        this.reservationService = reservation;
        this.calendarRepository = calendarRepository;
        this.mainPresenter = mainPresenter;
        this.mainView = mainView;
    }


    @Override
    public void execute() {
        try {
            reservationService.encoderReservation(calendarRepository, mainPresenter);
        } catch (IllegalArgumentException | IllegalTimeException e) {
            mainView.show(e.getMessage());
        }
    }
}
