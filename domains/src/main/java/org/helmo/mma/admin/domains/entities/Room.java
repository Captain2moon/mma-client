package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.util.Objects;

public class Room {
    private final IdRoom idRoom;
    private final String name;
    private final int capacity;

    public Room(IdRoom idRoom, String name, int capacity) {
        this.idRoom = Objects.requireNonNull(idRoom);
        this.name = Objects.requireNonNull(name);
        this.capacity = capacity;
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
