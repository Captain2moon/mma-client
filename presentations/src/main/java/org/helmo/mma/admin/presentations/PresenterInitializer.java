package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.entities.Event;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.entities.User;
import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.repository.ExportRepository;
import org.helmo.mma.admin.domains.repository.RoomRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.helmo.mma.admin.domains.repository.UserRepository;
import org.helmo.mma.admin.domains.service.*;
import org.helmo.mma.admin.presentations.view.View;

import java.util.Set;


public class PresenterInitializer {
    public Rooms initRooms(RoomRepository roomRepository, Set<Event> events) throws ReadException {
        Set<Room> rooms = roomRepository.read();
        Rooms allRoom = new AllRoom(rooms);
        allRoom.initEventToRoom(events);

        return allRoom;
    }

    public Users initUsers(UserRepository userRepository) throws ReadException {
        Set<User> users = userRepository.read();
        return new AllUser(users);
    }

    public ReservationService buildReservationService(View view, Rooms rooms, Users users, SqlDataStorage storage) {
        return new ReservationService(view, rooms, users, storage);
    }

    public ExportService buildExportService(Rooms rooms, Users users, SqlDataStorage storage, ExportRepository repo) {
        return new ExportProcessor(new ExportContext(rooms, users, storage, repo));
    }
}
