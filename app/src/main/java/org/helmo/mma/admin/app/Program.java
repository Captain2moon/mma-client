package org.helmo.mma.admin.app;

import joptsimple.OptionException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.CreateFileException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.infrastructures.dao.CalendarDaoJDBC;
import org.helmo.mma.admin.infrastructures.dao.RoomDaoJDBC;
import org.helmo.mma.admin.infrastructures.dao.ServiceDaoJDBC;
import org.helmo.mma.admin.infrastructures.dao.UserDaoJDBC;
import org.helmo.mma.admin.infrastructures.repository.*;
import org.helmo.mma.admin.infrastructures.storage.SqlDataStorageJDBC;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.PresenterContext;
import org.helmo.mma.admin.views.MainView;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;


public class Program {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final String FICHIER = "Fichier";
    private static final String BD = "BD";

    public static void main(String[] args) {
        MainView mainView = new MainView();
        try {
            String[] pathStr = mainView.checkArgument(args);
            if (pathStr[0].equals(FICHIER)) {
                createAppForFile(pathStr, mainView);
            } else if (pathStr[0].equals(BD)) {
                createAppForBd(pathStr, mainView);
            }
        } catch (OptionException | NullPointerException e) {
            mainView.show("argument requis dir manquant ou incorrect");
        } catch (IllegalArgumentException | CreateFileException | ReadException | IllegalStateException | SQLException e) {
            mainView.show(e.getMessage());
        } catch (Exception e) {
            LOGGER.error(e);
            mainView.show("Une erreur est survenue");
        }
    }

    private static void createAppForBd(String[] pathStr, MainView mainView) throws SQLException, ReadException {
        String url = pathStr[1];
        String[] itemConnection = url.split(";");
        String[] urlElements = itemConnection[0].split(":");

        String urlBd = "jdbc:mysql://" + urlElements[1] + ":" + urlElements[2] + "/" + urlElements[0].toUpperCase();
        String matricule = itemConnection[1].split("=")[1].toUpperCase();
        String mdp = itemConnection[2].split("=")[1];

        attemptMainPresenterInitialization(mainView, mdp, matricule, urlBd);
    }

    private static void attemptMainPresenterInitialization(MainView mainView, String mdp, String matricule, String urlBd) throws SQLException, ReadException {
        if (!mdp.equals(matricule.substring(3))) {
            mainView.show("Mot de passe incorrect");
        } else {
            try (Connection connection = DriverManager.getConnection(urlBd, matricule, mdp)) {
                RoomRepository roomRepository = new RoomDaoJDBC(connection);
                UserRepository userRepository = new UserDaoJDBC(connection);
                CalendarRepository calendarRepository = new CalendarDaoJDBC(connection);
                SqlDataStorage dataStorage = new SqlDataStorageJDBC(connection);
                ExportRepository exportRepository = new IcsExportRepository();
                ImportRepository importRepository = new IcsImportRepository();
                PresenterContext context = new PresenterContext(roomRepository, userRepository, calendarRepository, exportRepository, importRepository);
                new MainPresenter(mainView, context, dataStorage);
            }
        }
    }

    private static void createAppForFile(String[] pathStr, MainView mainView) throws CreateFileException, ReadException {
        Path path = Path.of(pathStr[1]);
        RoomRepository roomRepository = new CsvRoomRepository(path.resolve("room.csv"));
        UserRepository userRepository = new CsvUserRepository(path.resolve("user.csv"));
        CalendarRepository icsCalandarRepository =  new IcsCalendarRepository(path.resolve("calendar.ics"));
        PresenterContext context = new PresenterContext(roomRepository, userRepository, icsCalandarRepository, null, null);
        new MainPresenter(mainView, context, null);
    }
}
