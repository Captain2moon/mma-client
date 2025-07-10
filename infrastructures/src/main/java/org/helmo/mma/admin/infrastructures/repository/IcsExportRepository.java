package org.helmo.mma.admin.infrastructures.repository;

import net.fortuna.ical4j.model.Calendar;
import net.fortuna.ical4j.model.property.ProdId;
import net.fortuna.ical4j.model.property.immutable.ImmutableVersion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdEvent;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.ExportRepository;
import org.helmo.mma.admin.infrastructures.repository.service.IcsEventService;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class IcsExportRepository implements ExportRepository {
    private static final Logger LOGGER = LogManager.getLogger();
    private final Calendar calendar;
    private final IcsEventService icsEventService;

    public IcsExportRepository() {
        this.calendar = new Calendar();
        calendar.add(new ProdId("-//MMA//Calendar App//export//FR"));
        calendar.add(ImmutableVersion.VERSION_2_0);

        this.icsEventService = new IcsEventService();
    }

    @Override
    public void export(List<Event> events, Map<Matricule, User> users, Map<IdEvent, List<String>> services, String path) throws WriteFileException {
        for (Event event : events) {
            User user = users.get(event.matricule());
            IdEvent key = new IdEvent(event.idRoom(), event.start());

            List<String> servicesList = services.get(key);

            calendar.add(icsEventService.addEventWithServices(event, user.getFullName(), user.getEmail(), servicesList));

        }

        Path filePath = Paths.get(path);
        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            writer.write(calendar.toString());
        } catch (IOException e) {
            LOGGER.error("Erreur lors de l'export");
            throw new WriteFileException("Erreur lors de l'export");
        }
    }
}
