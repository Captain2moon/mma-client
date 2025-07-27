package org.helmo.mma.admin.presentations.view;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.model.CalendarViewModel;
import org.helmo.mma.admin.presentations.view.model.ProposalReservation;

import java.util.List;

/**
 * Interface defining the contract for displaying elements in the application.
 * <p>
 * The {@code View} interface provides methods to display messages, calendars, menus,
 * and reservation-related data. It also allows initializing the presenter within the view
 * for managing interactions between the user interface and application logic.
 * </p>
 */

public interface View {
    /**
     * Displays a message to the user.
     *
     * @param message the message to display.
     */
    void show(String message);

    /**
     * Displays a calendar view.
     *
     * @param calandare the calendar data to display, represented by a {@code CalendarViewModel}.
     */
    void showCalandare(CalendarViewModel calandare);

    /**
     * Displays the main menu to the user.
     */
    void menu();

    /**
     * Initializes the presenter within the view.
     *
     * @param presenter the presenter to associate with this view.
     */
    void setPresenter(MainPresenter presenter);
    /**
     * Displays a menu for booking a reservation.
     *
     * @return an array of strings containing reservation data entered by the user.
     */
    String[] book(List<String> service);

    List<String> exportData();

    /**
     * Prompts the user to select a date.
     *
     * @return the date chosen by the user as a {@code String}.
     */
    String choixDate();

    /**
     * Displays a menu for searching reservations based on specific criteria.
     *
     * @return an array of strings containing the search criteria.
     */
    String[] encoderReservationRecherche();

    /**
     * Prompts the user to enter data for potential reservations.
     *
     * @return an array of strings containing the potential reservation data.
     */
    String[] encodeDatePotentialReservation();

    /**
     * Displays reservation details in a tabular format.
     *
     * @param proposalReservation the reservation proposal data to display, represented by a {@code ProposalReservation}.
     */
    void showTableurReservation(ProposalReservation proposalReservation);

    String getPathForImport();
}
