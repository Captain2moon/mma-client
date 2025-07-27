package org.helmo.mma.admin.presentations.menu;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ImportRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.helmo.mma.admin.domains.service.ReservationManager;
import org.helmo.mma.admin.domains.service.ReservationService;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.*;

public class ImportAction implements MenuAction {
    private static final Logger LOGGER = LogManager.getLogger();
    private final MainPresenter presenter;
    private final View view;
    private final ImportRepository importRepository;
    private final ReservationManager reservationService;

    private final Rooms rooms;
    public ImportAction(MainPresenter mainPresenter, View view, ImportRepository importRepository,
                        SqlDataStorage dataStorage, Rooms rooms) {
        this.presenter = mainPresenter;
        this.view = view;
        this.importRepository = importRepository;
        this.reservationService = new ReservationService(dataStorage);
        this.rooms = rooms;
    }

    @Override
    public void execute() {
        String path = view.getPathForImport();

        try {
            importFile(path);
            view.show("Reservation importé avec succés");
        } catch (ReadException | DataBaseException e) {
            LOGGER.error(e);
            view.show(e.getMessage());
        }

        presenter.createCalandar();
    }

    private void importFile(String pathString) throws ReadException, DataBaseException {
        validatePath(pathString);

        Map<Event, List<String>> eventsWithService = importRepository.importEvents(pathString);
        List<Event> importedEvent = new ArrayList<>(eventsWithService.keySet());

        importedEvent.sort(Comparator.comparing(Event::start));

        if(!checkNoOverlapInFile(importedEvent)) {
            return;
        }

        reservationService.importAndAddEventWithServices(importedEvent, eventsWithService);

//        importedEvent.forEach(event -> {
//            rooms.addEventToRoom(event, event.idRoom());
//        });
    }

    private boolean checkNoOverlapInFile(List<Event> importedEvent) {
        for (int i = 0; i < importedEvent.size() - 1; i++) {
           Event current = importedEvent.get(i);
           Event next = importedEvent.get(i + 1);


           if (next.overlaps(current)) {
              view.show("Erreur de l'import : il y a une superposition des events de l'import");
              return false;
           }
       }

        return true;
    }

    private boolean isEmpty(String path) {
        return path == null || path.isBlank();
    }

    private void validatePath(String pathString) throws ReadException {
        ensureNotEmpty(pathString);
        Path path = toPath(pathString);
        ensureValidFile(path);
        ensureIcsExtension(path);
    }

    private static void ensureIcsExtension(Path path) throws ReadException {
        if (!path.toString().toLowerCase().endsWith(".ics")) {
            throw new ReadException("Le fichier doit avoir une extension .ics");
        }
    }

    private static void ensureValidFile(Path path) throws ReadException {
        if (!path.isAbsolute() || !Files.exists(path) || !Files.isRegularFile(path) || !Files.isReadable(path)) {
            throw new ReadException("Chemin invalide ou fichier illisible : " + path);
        }
    }

    private static Path toPath(String pathString) throws ReadException {
        Path path;
        try {
            path = Path.of(pathString);
        } catch (InvalidPathException e) {
            throw new ReadException("Chemin invalide: " + pathString);
        }
        return path;
    }

    private void ensureNotEmpty(String pathString) throws ReadException {
        if (isEmpty(pathString)) {
            throw new ReadException("Le chemin est vide");
        }
    }
}
