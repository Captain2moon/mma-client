package org.helmo.mma.admin.app;

import joptsimple.OptionException;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvRoomRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.helmo.mma.admin.infrastructures.repository.IcsCalendarRepository;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.views.MainView;

import java.nio.file.Path;


public class Program {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        try {
            String pathStr = mainView.checkArgument(args);
            Path path = Path.of(pathStr);
            RoomRepository roomRepository = new CsvRoomRepository(path.resolve("room.csv"));
            UserRepository userRepository = new CsvUserRepository(path.resolve("user.csv"));
            CalendarRepository icsCalandarRepository =  new IcsCalendarRepository(path.resolve("calendar.ics"));

            new MainPresenter(mainView, roomRepository, userRepository, icsCalandarRepository);
        } catch (OptionException |NullPointerException e) {
            mainView.show("argument requis dir manquant ou incorrect");
        } catch (IllegalArgumentException | CreateFileException | ReadException | IllegalStateException e) {
            mainView.show(e.getMessage());
        }
    }
}
