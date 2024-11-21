package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.view.View;

/**
 * Represents an action in the menu to exit or terminate the application.
 * <p>
 * This action is responsible for displaying a farewell message to the user
 * before the application exits.
 * </p>
 */
public class ExitAction implements MenuAction {
    private final View mainView;

    /**
     * Constructs an {@code ExitAction} with the specified view.
     *
     * @param mainView the view used to display the farewell message to the user.
     */
    public ExitAction(View mainView) {
        this.mainView = mainView;
    }
    @Override
    public void execute() {
        mainView.show("En revoir");
    }
}
