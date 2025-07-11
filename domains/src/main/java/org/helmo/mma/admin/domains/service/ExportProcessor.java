package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.time.LocalDate;
import java.util.*;

public class ExportProcessor implements ExportService {
    private final ExportContext context;

    public ExportProcessor(ExportContext exportContext) {
        this.context = exportContext;
    }

    @Override
    public void processExport(IdRoom id, LocalDate start, LocalDate end, String path) throws ReadException, WriteFileException {
        List<Event> events = context.rooms().getAllEventsInPeriod(id, start, end);
        Set<Matricule> matricules = new HashSet<>();
        for (Event event : events) {
            matricules.add(event.matricule());
        }

        Map<Matricule, User> users = context.users().getUsers(matricules);
        Map<IdEvent, List<String>> servicesByEvent = extractServicesByEvent(events);

        context.exportRepository().export(events, users, servicesByEvent, path);
    }

    private Map<IdEvent, List<String>> extractServicesByEvent(List<Event> events) throws ReadException {
        Map<IdEvent, List<String>> map = new HashMap<>();
        var calendar  = context.sqlDataStorage().getCalendarRepository();
        var reservationRepo = context.sqlDataStorage().getReservationServiceRepository();
        var serviceRepo = context.sqlDataStorage().getServiceRepository();

        for (Event e : events) {
            int id = calendar.getID(e.idRoom().getId(), e.start());
            List<Integer> serviceIds = reservationRepo.getServices(id);
            List<String> names = new ArrayList<>();
            for (int sid : serviceIds) {
                names.add(serviceRepo.getLabel(sid));
            }
            map.put(new IdEvent(e.idRoom(), e.start()), names);
        }

        return map;
    }
}
