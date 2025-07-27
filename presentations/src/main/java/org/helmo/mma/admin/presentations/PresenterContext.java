package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.repository.*;

public record PresenterContext(RoomRepository roomRepository, UserRepository userRepository, CalendarRepository calendarRepository,
                               ExportRepository exportRepository, ImportRepository importRepository) {
}
