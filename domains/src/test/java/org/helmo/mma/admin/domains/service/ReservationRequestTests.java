package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.entities.Reservation;
import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.objet_value.Matricule;
import org.helmo.mma.admin.domains.repository.CalendarRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

public class ReservationRequestTests {
    private Rooms allRoom;
    private Users allUser;
    private ReservationRequest request;
    private CalendarRepository calendarRepository;
    private String[] data;

    @BeforeEach
    public void setUp() {
        Set<Room> rooms = new HashSet<>();

        rooms.add(new Room(new IdRoom("LC2"), "Learning Center 2", 20));
        this.allRoom = new AllRoom(rooms);
        this.allUser = Mockito.mock(Users.class);
        this.calendarRepository = Mockito.mock(CalendarRepository.class);
        this.data = new String[]{
                "LC2",
                "Q230182",
                LocalDateTime.of(2030,10,5,10,0).toString(),
                LocalDateTime.of(2030,10,5,12,0).toString(),
                "C'est un test",
                "4"
        };

        this.request = new ReservationRequest(data);

        when(allUser.dataUser(new Matricule("Q230182"))).thenReturn(List.of("John", "Doe"));
    }

    @Test
    void givenValideReservation_whenCallEncodeReservation_thenReturnMessage() throws Exception {
        String result = """
                
                Réservation encodée
                Tableau a jour
                Calendar.ics a jour
                2
                
                """;
        SqlDataStorage dataStorage = Mockito.mock(SqlDataStorage.class);

        String message = request.encodeReservation(data, allRoom, allUser, calendarRepository, dataStorage);

        assertEquals(result, message);

    }


}
