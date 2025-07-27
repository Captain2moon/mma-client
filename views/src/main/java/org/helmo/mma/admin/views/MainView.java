package org.helmo.mma.admin.views;

import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;
import org.helmo.mma.admin.presentations.view.model.CalendarViewModel;
import org.helmo.mma.admin.presentations.view.model.ProposalReservation;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * View principale de l'application qui affiche des élements en console
 */
public class MainView implements View {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Scanner SCANNER = new Scanner(System.in);

    private MainPresenter presenter;


    /**
     * Vérifier lors du lancement si les arguments de lancement sont correct.
     * il commence -d suivie du path de dossier de ressource principale
     *
     * @param args l'argument à vérifier
     * @return un path vers le chemin du dossier resources
     * @throws OptionException lancé si le premier argument est incorrect ou pas présent (-d)
     * @throws IllegalArgumentException lancé si le seconde argument est incorrect ou pas présent (path)
     */
    public String[] checkArgument(String[] args) throws OptionException, IllegalArgumentException {
        OptionParser parser = new OptionParser();
        parser.acceptsAll(List.of("d", "directory")).withOptionalArg();
        parser.acceptsAll(List.of("db", "database")).withOptionalArg();
        OptionSet options = parser.parse(args);

        String[] pathStr = new String[2];


        if (options.has("d") || options.has("directory")) {
            checkPath(pathStr, options);
        } else {
            checkUrl(pathStr, options);
        }

        return pathStr;
    }

    private void checkUrl(String[] pathStr, OptionSet options) {
        String url = options.has("db") ? (String) options.valueOf("db")
                : (String) options.valueOf("database");

        if (!url.matches("([a-z]\\d{6}):192.168.132.200:13306;user=\\1;pwd=\\d{4}")) {
            LOGGER.error("L'url est incorrect (q230182:192.168.132.200:13306;user=matricule;pwd=les 4 dernier lettre du matricule)");
            throw new IllegalArgumentException("argument requis dir manquant ou incorrect");
        }
        pathStr[0] = "BD";
        pathStr[1] = url;
    }

    private void checkPath(String[] pathStr, OptionSet options) {
        String pathFile = options.has("d") ?
                (String) options.valueOf("d") : (String) options.valueOf("directory");
        Path path = Paths.get(pathFile);

        if (!path.toFile().exists()) {
            LOGGER.error("Path " + pathStr + " does not exist");
            throw new IllegalArgumentException("argument requis dir manquant ou incorrect");
        }
        pathStr[0] = "Fichier";
        pathStr[1] = pathFile;
    }

    @Override
    public void showTableurReservation(ProposalReservation proposalReservation) {
        System.out.println(proposalReservation.getFormattedTable());
    }

    @Override
    public String[] encodeDatePotentialReservation() {
        String[] datePotentialReservation = new String[3];

        datePotentialReservation[0] = choixDate();

        System.out.println("Indiquer le nombre de personne: ");
        datePotentialReservation[1] = SCANNER.nextLine();
        checkCountPeople(datePotentialReservation);

        System.out.println("Indiquer la durée: ");
        datePotentialReservation[2] = SCANNER.nextLine();
        checkDuration(datePotentialReservation);

        return datePotentialReservation;
    }

    private static void checkDuration(String[] datePotentialReservation) {
        while (Integer.parseInt(datePotentialReservation[1]) < 0) {
            SCANNER.nextLine();
            System.out.println("La durée doit être positive ! Indiquer la durée: ");
            datePotentialReservation[2] = SCANNER.nextLine();
        }
    }

    private void checkCountPeople(String[] datePotentialReservation) {
        while (Integer.parseInt(datePotentialReservation[1]) < 0) {
            SCANNER.nextLine();
            System.out.println("Le nombre de personne doit être positive ! Indiquer le nombre de personne: ");
            datePotentialReservation[1] = SCANNER.nextLine();
        }
    }

    @Override
    public String[] encoderReservationRecherche() {
        String[] data = new String[3];

        data[0] = choixDate();
        do {
            System.out.println("Quels est l'id de la salle: ");
            data[1] = SCANNER.nextLine().toUpperCase();
        } while (!data[1].matches("^[A-Z]{2}\\d$") || !presenter.existIdRoom(data[1]));

        do {
            System.out.println("Quels est l'heure de la reservation (exemple: 8:00 ou 8:30): ");
            data[2] = SCANNER.nextLine();
        } while (!data[2].matches("^(?:[01]\\d|2[0-3]):(?:00|30)$"));

        return data;
    }

    @Override
    public void setPresenter(MainPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void menu() {
        System.out.println(
                """
                
                MMA Admin
                
                1. Afficher la reservation d'une date donnee
                2. Reserver
                3. Rechercher une reservation
                4. Trouver une potentiel reservation
                5. Exporter un fichier des salles occupées
                6. Importé les donnée des salles occupées
                7. Quitter
                
                Quels option voulez-vous activez: 
                
                """);

        int choix = isRightChoix();
        SCANNER.nextLine();
        System.out.println();

        presenter.gestionMenu(choix);
    }

    @Override
    public void show(String message) {
        System.err.println(message);
    }

    @Override
    public void showCalandare(CalendarViewModel calandare) {
        String[][] tabCalendar = calandare.getCalendar();

        for (String[] row : tabCalendar) {
            for (String calandareStr : row) {
                System.out.print(calandareStr);
            }
            System.out.println("| ");
        }
    }

    @Override
    public String[] book(List<String> listService) {
        String[] dataReservation = new String[6];
        List<String> idService = new ArrayList<>();
        checkExistUserRoom(dataReservation);

        dataReservation[2] = addDateWithHour("Indiquer la date et heure de debut (yyyy-mm-ddThh:mm): ");
        dataReservation[3] = addDateWithHour("Indiquer la date et heure de fin (yyyy-mm-ddThh:mm): ");

        System.out.println("Indiquer la description: ");
        dataReservation[4] = SCANNER.nextLine();
        System.out.println("Indiquer la nombre de personne: ");
        dataReservation[5] = SCANNER.nextLine();

        getService(listService, idService);

        return mergeArrayReservationService(idService, dataReservation);
    }

    @Override
    public List<String> exportData() {
       List<String> dataExport = new ArrayList<>(4);

       System.out.println("Indiquer la salle (exemple: A00)");
       String room = SCANNER.nextLine().toUpperCase();
       while(!room.matches("^[A-Z]{2}\\d$")) {
           System.out.println("Format incorrect: ");
           room = SCANNER.nextLine().toUpperCase();
       }
       dataExport.add(room);
       dataExport.add(addDate("Indiquer la date et heure de debut (yyyy-mm-dd): "));
       dataExport.add(addDate("Indiquer la date et heure de fin (yyyy-mm-dd): "));

       System.out.println("Indiquer le chemin du fichier (chemin absolue): ");
       dataExport.add(SCANNER.nextLine().toLowerCase());
       return dataExport;
    }

    private String[] mergeArrayReservationService(List<String> idService, String[] dataReservation) {
        String[] idServiceArray = idService.toArray(new String[0]);
        String[] data = new String[dataReservation.length + idServiceArray.length];

        System.arraycopy(dataReservation, 0, data, 0, dataReservation.length);
        System.arraycopy(idServiceArray, 0, data, dataReservation.length, idServiceArray.length);
        return data;
    }

    private void getService(List<String> listService, List<String> idService) {
        if (!listService.isEmpty()) {
            String choix = "";
            do {
                System.out.println("Voulez vous un service: (o = oui/ n = non)");
                choix = SCANNER.nextLine();
                addService(listService, idService, choix);
            } while ("o".equals(choix) || "O".equals(choix));
        }
    }

    private  void addService(List<String> listService, List<String> idService, String choix) {
        if ("o".equals(choix) || "O".equals(choix)) {
            System.out.println("Quel service voulez vous : ");
            for (var service : listService) {
                System.out.println(service);
            }
            String id = SCANNER.nextLine();

            if (!idService.contains(id)) {
                idService.add(id);
            } else {
                System.out.println("Vous avez deja selectione le service " + id);
            }
        }
    }

    @Override
    public String choixDate() {
        String date;
        do {
            System.out.println("Indiquer la date (yyyy-mm-dd): ");
            date = SCANNER.nextLine();
        } while (!date.matches("^(?:19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$"));

        return date;
    }

    @Override
    public String getPathForImport() {
        System.out.println("Indiquer le chemin du fichier (chemin absolue): ");

        return SCANNER.nextLine();
    }

    private void checkExistUserRoom(String[] data) {
        System.out.println("Indiquer la salle: ");
        data[0] = SCANNER.nextLine().toUpperCase();
        while (!data[0].matches("^[A-Z]{2}\\d$") || !presenter.existIdRoom(data[0])) {
            System.out.println("Salle inconnu: ");
            data[0] = SCANNER.nextLine().toUpperCase();
        }

        System.out.println("Indiquer la user: ");
        data[1] = SCANNER.nextLine().toUpperCase();

        while (!data[1].matches("^[A-Z]\\d{6}$") || !presenter.existMatricule(data[1])) {
            System.out.println("user inconnu: ");
            data[1] = SCANNER.nextLine().toUpperCase();
        }
    }

    private String addDateWithHour(String message) {
        String date;
        do {
            System.out.println(message);
            date = SCANNER.nextLine();
        } while (!date.matches("^(?:19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])T([01]\\d|2[0-3]):([0-5]\\d)$"));

        return date;
    }

    private String addDate(String message) {
        String date;
        do {
            System.out.println(message);
            date = SCANNER.nextLine();
        } while (!date.matches("(?:19|20)\\d{2}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])"));

        return date;
    }


    private int isRightChoix() {
        int choix = SCANNER.nextInt();

        while (!presenter.isChoiseRigh(choix)) {
            System.out.println("Veuillez-reintroduire votre choix: ");
            choix = SCANNER.nextInt();
        }
        return choix;
    }
}
