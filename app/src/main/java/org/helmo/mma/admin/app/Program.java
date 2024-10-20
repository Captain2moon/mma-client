package org.helmo.mma.admin.app;

import joptsimple.OptionException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.domains.service.WorkingDaySlots;
import org.helmo.mma.admin.infrastructures.repository.CsvRoomRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.helmo.mma.admin.infrastructures.repository.IcsCalandarRepository;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.views.MainView;

import java.nio.file.Path;
import java.time.LocalTime;


public class Program {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        try {
            Path path = mainView.checkArgument(args);
            RoomRepository roomRepository = new CsvRoomRepository(path.resolve("room.csv"));
            UserRepository userRepository = new CsvUserRepository(path.resolve("user.csv"));

            MainPresenter presenter = new MainPresenter(mainView, roomRepository, userRepository);
            IcsCalandarRepository icsCalandarRepository =
                    new IcsCalandarRepository(path.resolve("calendar.ics"));
            icsCalandarRepository.readFile();
        } catch (OptionException | IllegalArgumentException e) {
            mainView.show("argument requis dir manquant ou incorrect");
        } catch (ReadFileException e) {
            throw new RuntimeException(e);
        }
    }
}
