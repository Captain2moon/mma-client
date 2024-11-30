package org.helmo.mma.admin.domains.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.exception.DataBaseException;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe qui gére les requêts de reservation. En verifiant si tout les donnée sont valable
 */
public class ReservationRequest implements Request{
    private static final int START_POSITION_SERVICE = 6;

    private final IdRoom idRoom;
    private final LocalDate date;
    private final LocalTime startTime;
    private final LocalTime endTime;

    /**
     * Constructeur qui initialise les donnée à vérifier (la salle et les date)
     *
     * @param data les donnée d'un réservation
     */
    public ReservationRequest(String... data) {
        this.idRoom = new IdRoom(data[0]);

        this.date = LocalDate.parse(getDate(data[2]));

        LocalTime start = LocalTime.parse(getTime(data[2]));
        LocalTime end = LocalTime.parse(getTime(data[3]));

        checkDate(data[2]);
        checkTime(start, end);

        this.startTime = start;
        this.endTime = end;
    }

    //todo: modifer l'entré sqlDataStorage
    @Override
    public String encodeReservation(String[] dataReservation, Rooms allRoom, Users allUser,
                                    CalendarRepository calendarRepository, SqlDataStorage dataStorage) throws WriteFileException, DataBaseException {
        Reservation reservation = new Reservation(dataReservation);
        if (canBook(reservation, allRoom)) {
            Event event = new Event(reservation);
            allRoom.addEventToRoom(event, idRoom);
            List<String> dataUser = allUser.dataUser(event.matricule());
            encodeReservation(dataReservation, calendarRepository, dataStorage, event, dataUser);

            return  """
                    
                    Réservation encodée
                    Tableau a jour
                    Calendar.ics a jour
                    2
                    
                    """;
        } else {
            throw new IllegalArgumentException("Erreur dans l'encodage de l'event");
        }
    }

    private void encodeReservation(String[] dataReservation, CalendarRepository calendarRepository, SqlDataStorage dataStorage, Event event, List<String> dataUser) throws WriteFileException, DataBaseException {
        if (dataReservation.length == START_POSITION_SERVICE) { // pour les fichier et si on à pas de service lors d'une ecriture en bd
            calendarRepository.addEvent(event, dataUser.getFirst(), dataUser.getLast());
        } else {
           ReservationService reservationService = new ReservationService(dataStorage);
           List<Integer> services = new ArrayList<>();
           for (int i = START_POSITION_SERVICE; i < dataReservation.length; i++) {
               services.add(Integer.parseInt(dataReservation[i]));
           }
           reservationService.addReservation(event, services);
        }
    }

    private boolean canBook(Reservation reservation, Rooms rooms) {
        WorkingDaySlots slots = new WorkingDaySlots();
        slots.createSlots(startTime, endTime);
        List<LocalTime> slotsList = slots.getSlots();

        if (!rooms.canOccupy(reservation.count(), reservation.idRoom())) {
            throw new IllegalArgumentException("Capacite insuffisante");
        }

        for (LocalTime time : slotsList) {
            if (!rooms.isAvailable(LocalDateTime.of(date, time), reservation.idRoom())) {
                throw new IllegalTimeException("L'heure est deja occuper");
            }
        }

        return true;
    }

    private String getDate(String data) {
        return data.split("T")[0];
    }

    private String getTime(String data) {
        return data.split("T")[1];
    }


    private void checkDate(String date) {
        LocalDateTime localDate = LocalDateTime.parse(date);

        if (localDate.isBefore(LocalDateTime.now())) {
            throw new IllegalTimeException("Tu ne peux pas reserver dans le passe");
        }
    }

    private static void checkTime(LocalTime start, LocalTime end) {
        if (start.equals(end)) {
            throw new IllegalTimeException("Tu dois au moins reserver pour 30 minutes");
        }


        if (start.isBefore(LocalTime.of(8,0)) || end.isAfter(LocalTime.of(18,0))) {
            throw new IllegalTimeException("L'heure de début et/ou de fin sont hors de la période d'école");
        }
    }
}
