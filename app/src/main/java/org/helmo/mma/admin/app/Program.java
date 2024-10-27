package org.helmo.mma.admin.app;

import joptsimple.OptionException;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.FormatException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvRoomRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.helmo.mma.admin.infrastructures.repository.IcsCalandarRepository;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.views.MainView;

import java.nio.file.Path;


public class Program {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        try {
            Path path = mainView.checkArgument(args);
            RoomRepository roomRepository = new CsvRoomRepository(path.resolve("room.csv"));
            UserRepository userRepository = new CsvUserRepository(path.resolve("user.csv"));
            CalendarRepository icsCalandarRepository =  new IcsCalandarRepository(path.resolve("calendar.ics"));

            new MainPresenter(mainView, roomRepository, userRepository, icsCalandarRepository);
        } catch (OptionException  e) {
            mainView.show("argument requis dir manquant ou incorrect");
        } catch (IllegalArgumentException | CreateFileException | ReadFileException | IllegalStateException e) {
            mainView.show(e.getMessage());
        }
    }
}
