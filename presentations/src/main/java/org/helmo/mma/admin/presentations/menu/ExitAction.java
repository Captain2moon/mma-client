package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.view.View;

public class ExitAction implements MenuAction {
    private final View mainView;

    public ExitAction(View mainView) {
        this.mainView = mainView;
    }
    @Override
    public void execute() {
        mainView.show("En revoir");
    }
}
