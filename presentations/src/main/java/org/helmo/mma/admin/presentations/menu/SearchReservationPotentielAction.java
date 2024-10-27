package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;

public class SearchReservationPotentielAction implements MenuAction {
    private final ReservationService reservationService;
    private final MainPresenter presenter;

    public SearchReservationPotentielAction(ReservationService reservationService, MainPresenter presenter) {
        this.reservationService = reservationService;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        reservationService.searchPotentialReservation();
        presenter.createCalandar();
    }
}
