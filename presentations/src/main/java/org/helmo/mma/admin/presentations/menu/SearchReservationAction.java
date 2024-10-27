package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;

public class SearchReservationAction implements MenuAction {
    private final ReservationService reservationService;
    private final MainPresenter presenter;

    public SearchReservationAction(ReservationService reservationService, MainPresenter presenter) {
        this.reservationService = reservationService;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        reservationService.searchReservation();
        presenter.createCalandar();
    }
}
