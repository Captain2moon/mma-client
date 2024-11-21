package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;

/**
 * Represents an action in the menu to search for potential reservations.
 * <p>
 * This action uses the {@code ReservationService} to perform a search for potential reservations
 * and updates the calendar view through the {@code MainPresenter}.
 * </p>
 */
public class SearchReservationPotentielAction implements MenuAction {
    private final ReservationService reservationService;
    private final MainPresenter presenter;

    /**
     * Constructs a {@code SearchReservationPotentielAction} with the specified reservation service
     * and presenter.
     *
     * @param reservationService the service responsible for handling the search for potential reservations.
     * @param presenter the presenter responsible for updating the calendar view.
     */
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
