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
 * todo: Faire les message de confirmation et d'erreur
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
        IdRoom id = new IdRoom(dataExport.getFirst());
        String pathAbsolue = dataExport.getLast();

        boolean error = checkDate(start, end) || checkPath(Path.of(pathAbsolue));

        if (tryRunExport(error, id, start, end, pathAbsolue)) {
            return;
        }


        presenter.createCalandar();
    }

    private boolean tryRunExport(boolean error, IdRoom id, LocalDate start, LocalDate end, String path) {
        if (error) {
            return false;
        }

        try {
            processor.processExport(id, start, end, path);
        } catch (ReadException e) {
            LOGGER.fatal("Erreur de lecture", e);
            view.show("Erreur lors de la lecture des réservations");
            return true;
        } catch (WriteFileException e) {
            LOGGER.error("Erreur d'écriture", e);
            view.show("Erreur lors de la création du fichier");
        }

        return false;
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
