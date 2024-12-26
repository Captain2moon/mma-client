package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;

/**
 * Represents an action in the menu to search for reservations.
 * <p>
 * This action uses the {@code ReservationService} to perform a search for reservations
 * and updates the calendar view through the {@code MainPresenter}.
 * </p>
 */
public class SearchReservationAction implements MenuAction {
    private final ReservationService reservationService;
    private final MainPresenter presenter;

    /**
     * Constructs a {@code SearchReservationAction} with the specified reservation service
     * and presenter.
     *
     * @param reservationService the service responsible for handling reservation searches.
     * @param presenter the presenter responsible for updating the calendar view.
     */
    public SearchReservationAction(ReservationService reservationService, MainPresenter presenter) {
        this.reservationService = reservationService;
        this.presenter = presenter;
    }

    @Override
    public void execute() throws DataBaseException {
        reservationService.searchReservation();
        presenter.createCalandar();
    }
}
