package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.Users;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Représent une salle dans le systéme
 * <p>
 *     Cette classe contient des informations essentielles concernant un utilisateur
 *     notament son id, son nom et sa capacité
 * </p>
 *
 * @version 1.0
 * @author Jason Engels
 */
public class Room {
    private final IdRoom idRoom;
    private final String name;
    private final int capacity;
    private final Set<Event> events;

    /**
     * Crée une salle à partir de son id, nom et capacité
     *
     * @param idRoom l'id de la salle en form XX0 (X = un lettre majuscule, 0 un chiffre)
     * @param name le nom de la salle
     * @param capacity le nombre de personne que la salle peux contenir
     */
    public Room(IdRoom idRoom, String name, int capacity) {
        this.idRoom = Objects.requireNonNull(idRoom);
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
        this.events = new HashSet<>();
    }

    public IdRoom getIdRoom() {
        return idRoom;
    }

    /**
     * Retourne l'id de la salle en format string
     *
     * @return un string représentant l'id de la salle
     */
    public String getIdString() {
        return idRoom.getId();
    }

    public int getCapacity() {
        return capacity;
    }

    /**
     * Ajout un évenement à la salle
     *
     * @param event l'évenement à ajouter
     */
    public void add(Event event) {
        events.add(Objects.requireNonNull(event));
    }

    /**
     * Vérifie que la salle est libre à la date et l'heure indiquer. Si la date et l'heure ne se trouve pas entre
     * la la date et heure de début et de fin (ou égal à une des deux) retourne true
     *
     * @param dateTime l'heure à la quelle la salle est vérifier
     * @return true si la salle est libre à la date et heure indiquer
     */
    public boolean isAvailable(LocalDateTime dateTime) {
        for (Event event : events) {
            if (isBetween(dateTime, event)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Vérifie si la salle est assez grand pour être occuper par le nombre de personne
     *
     * @param capacity la capacité que on veux occuper
     * @return true si la salle est assez grand
     */
    public boolean canOccupy (int capacity) {
        return capacity <= this.capacity;
    }

    /**
     * Vérifie si un évent est occuper par la salle en fonction de la date et de l'heure
     *
     * @param data les données de recherche contient l'idRoom, la date et l'heure
     * @param allUser l'ensemble des users
     * @return un string composée de la salle et de sa capacité, de la date et de l'heure de débus et de fin, de la
     * déscription et du responsable avec son matricule et son email
     */
    public String getEvent (String[] data, Users allUser, List<String> services) {
        IdRoom idRoomEvent = new IdRoom(data[1]);
        LocalDate date = LocalDate.parse(data[0]);
        LocalTime time = LocalTime.parse(data[2]);

        LocalDateTime dateTime = LocalDateTime.of(date, time);

        for (Event event : events) {
            if (event.idRoom().equals(idRoomEvent) && event.isBetweenButNotEnd(dateTime)) {
                return createMessageReservation(event, allUser, services);
            }
        }

        return "aucun correspondance trouvee\n";
    }

    /**
     * Retourne les périodes libres d'évent pour le salle selon une durré minimal
     *
     * @param duration la durée minimal que dois faire la période
     * @param date la date où on crée la période
     * @return un list de deux LocaTime (start et end)
     */
    public List<LocalTime[]> getPeriode(int duration, LocalDate date) {
        List<LocalTime[]> periodes = new ArrayList<>();
        Duration minDuration = Duration.ofHours(duration);

        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(17, 0);

        List<Event> sortedEvents = sortedEvent(date);

        createPeriode(startTime, sortedEvents, minDuration, periodes, endTime);

        return periodes;
    }

    /**
     * Récupère tous les événements dont la date de début est comprise entre deux dates incluses.
     *
     *<p>
     *    Les événements retournés ont un date de débus supérieure ou égale à {@code start} et inférieur ou égal à {@code end}.
     *    La liste retournée est trié par date de début croissante.
     *</p>
     *
     * @param start la date de début de la période (inclus)
     * @param end la date de fin de la période (inclus)
     * @return une liste triée des événements qui commence dans la période spécifiée.
     */
    public List<Event> getAllEventsInPeriod(LocalDate start, LocalDate end) {
        return events.stream()
                .filter(event -> {
                    LocalDate eventStartDate = event.start().toLocalDate();
                    return ((eventStartDate.isEqual(start) || eventStartDate.isAfter(start)) &&
                            (eventStartDate.isEqual(end) || eventStartDate.isBefore(end)));
                })
                .sorted(Comparator.comparing(Event::start))
                .toList();
    }

    private void createPeriode(LocalTime startTime, List<Event> sortedEvents, Duration minDuration, List<LocalTime[]> periodes, LocalTime endTime) {
        LocalTime currentStartTime = startTime;

        for (Event event : sortedEvents) {
            LocalTime eventStartTime = event.start().toLocalTime();

            if (Duration.between(currentStartTime, eventStartTime).compareTo(minDuration) >= 0) {
                periodes.add(new LocalTime[]{currentStartTime, eventStartTime});
            }

            currentStartTime = event.end().toLocalTime();
        }

        if (Duration.between(currentStartTime, endTime).compareTo(minDuration) >= 0) {
            periodes.add(new LocalTime[]{currentStartTime, endTime});
        }
    }

    private List<Event> sortedEvent(LocalDate date) {
        return events.stream()
                .filter(event -> event.start().toLocalDate().equals(date))
                .sorted(Comparator.comparing(Event::start))
                .toList();
    }

    private String createMessageReservation(Event event, Users allUser, List<String> services) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh 'h' mm");
        User user = allUser.getUser(event.matricule());

        String mesReservation =
        """
        
        Salle: %s (Cap. %d)
        %s, de %s a %s
        Description: %s
        Responsable: %s (%s, %s)
        """.formatted(
                name,
                capacity,
                event.start().toLocalDate().toString(),
                event.start().format(formatter),
                event.end().format(formatter),
                event.summary(),
                user.getFullName(),
                user.getMatricule().getUserMatricule(),
                user.getEmail()
        );

        String service = !services.isEmpty() ? "Service: %s".formatted(String.join(", ", services)) : "";

        return mesReservation + service;

    }

    private boolean isBetween(LocalDateTime dateTime, Event event) {
        return event.isBetween(dateTime);
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof Room that && idRoom.equals(that.idRoom);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idRoom);
    }

    @Override
    public String toString() {

        return String.format("Room(IdRoom: %s, Name: %s, Capacity: %d)",
                idRoom.getId(), name, capacity);
    }

}
