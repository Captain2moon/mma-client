package org.helmo.mma.admin.presentations.menu;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.ExportService;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;

/**
 * todo: Faire les message de confirmation et d'erreur :
 * - Transfère la verif du matricule de la view au presenter
 */

public class ExportAction implements MenuAction {
    private static final Logger LOGGER = LogManager.getLogger();
    private final MainPresenter presenter;
    private final View view;

    private final ExportService processor;
    public ExportAction(MainPresenter presenter, View view, ExportService processor) {
        this.presenter = presenter;
        this.view = view;
        this.processor = processor;
    }

    @Override
    public void execute() {
        List<String> dataExport = view.exportData();

        LocalDate start = LocalDate.parse(dataExport.get(1));
        LocalDate end =  LocalDate.parse(dataExport.get(2));
        String id = dataExport.getFirst();
        String pathAbsolue = dataExport.getLast();

        String error = getErrorMessage(start, end, pathAbsolue, id);
        tryRunExport(error, id, start, end, pathAbsolue);


        presenter.createCalandar();
    }

    private void tryRunExport(String error, String idString, LocalDate start, LocalDate end, String path) {
        if (!error.isEmpty()) {
            view.show("\nFichier ics non créé\n" + error);
            return;
        }

        try {
            IdRoom id = new IdRoom(idString);
            processor.processExport(id, start, end, path);
            view.show("Fichier ics créé, valide et contenant les occupations correspondantes");
        } catch (ReadException e) {
            LOGGER.fatal("Erreur de lecture", e);
            view.show("Erreur lors de la lecture des réservations");
        } catch (WriteFileException e) {
            LOGGER.error("Erreur d'écriture", e);
            view.show("Erreur lors de la création du fichier");
        }
    }

    private String getErrorMessage(LocalDate start, LocalDate end, String  path, String id) {
        StringBuilder sb = new StringBuilder();

        if (checkRoom(id)) {
            sb.append("Salle non trouvée\n");
        }
        if (checkDate(start, end)) {
            sb.append("Période invalide\n");
        }

        if (checkPath(Path.of(path))) {
            sb.append("Chemin vers le fichier incorrect\n");
        }

        return sb.toString();
    }

    private boolean checkPath(Path path) {
        Path parent = path.getParent();

        return !path.isAbsolute() || parent == null || !Files.exists(parent) || !path.toString().toLowerCase().endsWith(".ics");
    }

    private boolean checkDate(LocalDate start, LocalDate end) {
        return start.isAfter(end);
    }

    private boolean checkRoom(String idRoom) {
        return !presenter.existIdRoom(idRoom);
    }
}
