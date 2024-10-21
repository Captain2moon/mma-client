/*
 * This source file is an example
 */
package org.helmo.mma.admin.views;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * View principale de l'application qui affiche des élements en console
 */
public class MainView implements View {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Scanner SCANNER = new Scanner(System.in);


    /**
     * Vérifier lors du lancement si les arguments de lancement sont correct.
     * il commence -d suivie du path de dossier de ressource principale
     *
     * @param args l'argument à vérifier
     * @return un path vers le chemin du dossier resources
     * @throws OptionException lancé si le premier argument est incorrect ou pas présent (-d)
     * @throws IllegalArgumentException lancé si le seconde argument est incorrect ou pas présent (path)
     */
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
    public void menu(MainPresenter presenter) {
        System.out.println();
        System.out.println("MMA Admin");
        System.out.println();
        System.out.println("1. consulter les disponibilites pour la date du lendemain");
        System.out.println("2. quitter");
        System.out.println();
        System.out.println("Quels option voulez-vous activez: ");

        int choix = isRightChoix(presenter);
        System.out.println();

        presenter.gestionMenu(choix);
    }

    private static int isRightChoix(MainPresenter presenter) {
        int choix = SCANNER.nextInt();

        while (!presenter.isChoiseRigh(choix)) {
            System.out.println("Veuillez-reintroduire votre choix: ");
            choix = SCANNER.nextInt();
        }
        return choix;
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
