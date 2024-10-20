/*
 * This source file is an example
 */
package org.helmo.mma.admin.views;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.presentations.view.View;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * View principale de l'application qui affiche des élements en console
 */
public class MainView implements View {
    private static final Logger LOGGER = LogManager.getLogger();

    public Path checkArgument(String[] args) throws OptionException, IllegalArgumentException {
        OptionParser parser = new OptionParser("d:");
        OptionSet options = parser.parse(args);

        String pathStr = (String) options.valueOf("d");
        Path path = Paths.get(pathStr);

        if (!path.toFile().exists()) {
            LOGGER.warn("Path " + pathStr + " does not exist");
            throw new IllegalArgumentException(pathStr + " does not exist");
        }

        return path;
    }

    @Override
    public void menu() {
        System.out.println("MMA Admin");
        System.out.println();
        System.out.println("1. consulter les disponibilites pour la date du lendemain");

    }

    @Override
    public void show(String message) {
        System.err.println(message);
    }

    @Override
    public void showCalandare(String[][] calandare) {
        for (String[] row : calandare) {
            for (String calandareStr : row) {
                System.out.print(calandareStr);
            }
            System.out.println("| ");
        }
    }
}
