package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.exception.IllegalTimeException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

public class ReservationRequest implements Request{
    private IdRoom idRoom;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    public ReservationRequest(String... data) {
        this.idRoom = new IdRoom(data[0]);

        this.date = LocalDate.parse(getDate(data[2]));

        LocalTime start = LocalTime.parse(getTime(data[2]));
        LocalTime end = LocalTime.parse(getTime(data[3]));

        if (start.isBefore(LocalTime.of(8,0)) || end.isAfter(LocalTime.of(18,0))) {
            throw new IllegalTimeException("L'heure de début et/ou de fin sont hors de la période d'école");
        }

        this.startTime = start;
        this.endTime = end;
    }

    private String getDate(String data) {
        return data.split("T")[0];
    }

    private String getTime(String data) {
        return data.split("T")[1];
    }

    @Override
    public boolean canBook(Reservation reservation, Rooms rooms) {
       Room room = rooms.getRoom(idRoom);
       WorkingDaySlots slots = new WorkingDaySlots();
       slots.createSlots(startTime, endTime);
       List<LocalTime> slotsList = slots.getSlots();

       if (!room.canOccupy(reservation.count())) {
           throw new IllegalArgumentException("Capacite insuffisante");
       }

       for (LocalTime time : slotsList) {
           if (!room.isAvailable(LocalDateTime.of(date, time))) {
               return false;
           }
       }

       return true;
    }
}
