package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;

public class MainPresenter {
    private final View mainView;

    public MainPresenter(View mainView, RoomRepository roomRepository, UserRepository userRepository) {
        this.mainView = mainView;

    }
}
