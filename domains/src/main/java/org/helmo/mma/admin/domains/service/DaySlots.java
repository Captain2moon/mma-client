package org.helmo.mma.admin.domains.service;

import java.time.LocalTime;
import java.util.List;

public interface DaySlots {
    void createSlots(LocalTime start, LocalTime end);
    List<LocalTime> getSlots();
}
