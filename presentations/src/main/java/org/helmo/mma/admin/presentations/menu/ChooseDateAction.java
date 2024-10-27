package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.time.LocalDate;

public class ChooseDateAction implements MenuAction {
    private final MainPresenter presenter;
    private final View view;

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
