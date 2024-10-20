package org.helmo.mma.admin.presentations.view;

import org.helmo.mma.admin.presentations.MainPresenter;

/**
 * Interface qui permet d'afficher des éléments
 */
public interface View {
    void show(String message);
    void showCalandare(String[][] calandare);
    void menu(MainPresenter presenter);
}
