package org.helmo.mma.admin.app;

import joptsimple.OptionException;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadFileException;
import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvRoomRepository;
import org.helmo.mma.admin.infrastructures.repository.CsvUserRepository;
import org.helmo.mma.admin.infrastructures.repository.IcsCalandarRepository;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.views.MainView;

import java.nio.file.Path;
import java.time.LocalDateTime;


public class Program {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        try {
            Path path = mainView.checkArgument(args);
            RoomRepository roomRepository = new CsvRoomRepository(path.resolve("room.csv"));
            UserRepository userRepository = new CsvUserRepository(path.resolve("user.csv"));
            CalendarRepository icsCalandarRepository =
                    new IcsCalandarRepository(path.resolve("calendar.ics"));

            icsCalandarRepository.writeRepository();
            icsCalandarRepository.addEvent(new Event(
                    new IdRoom("LC1"),
                    new Matricule("Q230182"),
                    LocalDateTime.of(2024,10,22,8,0),
                    LocalDateTime.of(2024,10,22,10,0),
                    "C'est un test",
                    "C'est un test"
            ), "Jason Engels", "j.engels@helmo.be");
            new MainPresenter(mainView, roomRepository, userRepository, icsCalandarRepository);
        } catch (OptionException  e) {
            mainView.show("argument requis dir manquant ou incorrect");
        } catch (IllegalArgumentException | CreateFileException | ReadFileException e) {
            mainView.show(e.getMessage());
        }
    }
}
