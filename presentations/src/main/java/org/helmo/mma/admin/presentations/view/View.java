package org.helmo.mma.admin.presentations.view;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.model.CalendarViewModel;
import org.helmo.mma.admin.presentations.view.model.ProposalReservation;

/**
 * Interface qui permet d'afficher des éléments
 */
public interface View {
    /**
     * Affiche un message
     *
     * @param message le message à afficher
     */
    void show(String message);

    /**
     * Affiche le calendrier
     *
     * @param calandare le calendrier à afficher
     */
    void showCalandare(CalendarViewModel calandare);

    /**
     * le menu  à afficher
     */
    void menu();

    /**
     * Inisialiser le presenter dans la view
     *
     * @param presenter le presenter
     */
    void setPresenter(MainPresenter presenter);

    /**
     * menu de reservatrion
     *
     * @return les données de reservation
     */
    String[] book();

    String choixDate();

    String[] encoderReservationRecherche();

    String[] encodeDatePotentialReservation();

    void showTableurReservation(ProposalReservation proposalReservation);
}
