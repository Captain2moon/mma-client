package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.ServiceRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.ReservationService;

import java.util.List;
import java.util.Set;

/**
 * Represents an action in the menu that handles the reservation process.
 * <p>
 * This action is responsible for encoding a reservation by interacting with the
 * {@code ReservationService} and the {@code CalendarRepository}. It delegates
 * the logic for encoding the reservation to the appropriate service components.
 * </p>
 */
public class ReservationAction implements MenuAction {
    private final ReservationService reservationService;
    private final CalendarRepository calendarRepository;
    private final SqlDataStorage dataStorage;

    private final MainPresenter mainPresenter;

    private final List<String> service;

    /**
     * Constructs a {@code ReservationAction} with the specified reservation service,
     * calendar repository, and main presenter.
     *
     * @param reservation the service responsible for handling reservation logic.
     * @param calendarRepository the repository for managing calendar-related data.
     * @param mainPresenter the main presenter for handling view updates.
     */
    public ReservationAction(ReservationService reservation, CalendarRepository calendarRepository, List<String> service,
                             MainPresenter mainPresenter, SqlDataStorage dataStorage) {
        this.reservationService = reservation;
        this.calendarRepository = calendarRepository;
        this.mainPresenter = mainPresenter;
        this.service = service;
        this.dataStorage = dataStorage;
    }


    @Override
    public void execute() {
        reservationService.encoderReservation(calendarRepository, mainPresenter, service, dataStorage);
    }
}
