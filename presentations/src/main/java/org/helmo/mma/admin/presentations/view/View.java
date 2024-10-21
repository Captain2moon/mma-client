package org.helmo.mma.admin.presentations.view;

import org.helmo.mma.admin.presentations.MainPresenter;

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
    void showCalandare(String[][] calandare);

    /**
     * le menu  à afficher
     */
    void menu();

    void setPresenter(MainPresenter presenter);

    String[] book();
}
