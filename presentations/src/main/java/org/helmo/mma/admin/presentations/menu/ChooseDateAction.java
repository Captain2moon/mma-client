package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.time.LocalDate;

/**
 * Represents an action in the menu to allow the user to choose a date.
 * <p>
 * This action handles the logic for receiving a date input from the user
 * via the provided view, then passing it to the {@code MainPresenter} for processing.
 * The action also triggers the creation of a calendar view based on the selected date.
 * </p>
 *
 */
public class ChooseDateAction implements MenuAction {
    private final MainPresenter presenter;
    private final View view;

    /**
     * Constructs a {@code ChooseDateAction} with the specified presenter and view.
     *
     * @param presenter the presenter that will handle the chosen date.
     * @param view the view used to get the user's input for the date.
     */
    public ChooseDateAction(final MainPresenter presenter, final View view) {
        this.presenter = presenter;
        this.view = view;
    }

    @Override
    public void execute() {
        presenter.setDate(LocalDate.parse(view.choixDate()));
        presenter.createCalandar();
    }
}
