package org.helmo.mma.admin.presentations.menu;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.*;
import org.helmo.mma.admin.domains.service.Rooms;
import org.helmo.mma.admin.domains.service.Users;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * todo: Faire les message de confirmation et d'erreur + refactoré exportAction et mainPresenter
 */

public class ExportAction implements MenuAction {
    private static final Logger LOGGER = LogManager.getLogger();
    private final MainPresenter presenter;
    private final Rooms rooms;
    private final Users allUser;
    private final View view;
    private final SqlDataStorage storage;
    private final ExportRepository exportRepository;
    public ExportAction(MainPresenter presenter, View view, Rooms rooms, Users users, SqlDataStorage storage, ExportRepository exportRepository) {
        this.presenter = presenter;
        this.view = view;
        this.rooms = rooms;
        this.allUser = users;
        this.storage = storage;
        this.exportRepository = exportRepository;
    }

    @Override
    public void execute() throws DataBaseException {
        boolean error = false;
        List<String> dataExport = view.exportData();

        LocalDate start = LocalDate.parse(dataExport.get(1));
        LocalDate end =  LocalDate.parse(dataExport.get(2));
        IdRoom id = new IdRoom(dataExport.getFirst());
        String pathAbsolue = dataExport.getLast();

        error = checkDateAndPath(start, end, pathAbsolue);

        if (tryRunExport(error, id, start, end, pathAbsolue)) {
            return;
        }


        presenter.createCalandar();
    }

    private boolean tryRunExport(boolean error, IdRoom id, LocalDate start, LocalDate end, String pathAbsolue) {
        try {
            if (!error) {
                List<Event> events = rooms.getAllEventsInPeriod(id, start, end);
                Set<Matricule> matricules = events.stream()
                        .map(Event::matricule)
                        .collect(Collectors.toSet());

                Map<Matricule, User> users = allUser.getUsers(matricules);
                Map<IdEvent, List<String>> servicesByEvent = new HashMap<>();

                for (Event event : events) {
                    ReservationBD calendar = storage.getCalendarRepository();
                    ReservationServiceRepository reservationServiceRepository = storage.getReservationServiceRepository();
                    ServiceRepository serviceRepository = storage.getServiceRepository();
                    int idEventBD = calendar.getID(event.idRoom().getId(), event.start());

                    List<Integer> services = reservationServiceRepository.getServices(idEventBD);
                    List<String> servicesNames = new ArrayList<>();

                    for (var service : services) {
                        String serviceName = serviceRepository.getLabel(service);
                        servicesNames.add(serviceName);
                    }

                   IdEvent idEvent = new IdEvent(event.idRoom(), event.start());
                   servicesByEvent.put(idEvent, servicesNames);
                }

                exportRepository.export(events, users, servicesByEvent, pathAbsolue);
            }
        } catch (ReadException e) {
           LOGGER.fatal("Error reading data", e);
           view.show("Erreur lors de la lecture des réservation");
            return true;
        } catch (WriteFileException e) {
            LOGGER.error("Error write file", e);
            view.show("Erreur lors de la création du fichier");
        }
        return false;
    }

    private boolean checkDateAndPath(LocalDate start, LocalDate end, String pathAbsolue) {
        boolean error;
        error = checkDate(start, end);

        Path path = Path.of(pathAbsolue);
        error = checkPath(path);
        return error;
    }

    private boolean checkPath(Path path) {
        Path parent = path.getParent();
        boolean error = false;

        if (!path.isAbsolute()) {
            view.show(String.format("Erreur : Le chemin \"%s\" n'est pas absolu.", path));
            error = true;
        } else if (parent == null || !Files.exists(parent)) {
            view.show("Erreur : Le dossier de destination n'existe pas.");
            error = true;
        }
        return error;
    }

    private boolean checkDate(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) {
            view.show("Erreur: La date de débus ne doit pas être après la date de fin");
           return true;
        }
        return false;
    }
}
