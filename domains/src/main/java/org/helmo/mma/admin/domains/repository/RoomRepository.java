package org.helmo.mma.admin.domains.repository;

import org.helmo.mma.admin.domains.entities.Room;
import org.helmo.mma.admin.domains.exception.ReadFileException;

import java.util.List;

public interface RoomRepository {
    List<Room> readFile() throws ReadFileException;
}
