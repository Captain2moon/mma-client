package org.helmo.mma.admin.presentations.view;

/**
 * Interface qui permet d'afficher des éléments
 */
public interface View {
    void show(String message);
    void showCalandare(String[][] calandare);
    void menu();
}
