package org.helmo.mma.admin.domains.service;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WorkingDaySlots implements DaySlots {
    private final List<LocalTime> slots;

    public WorkingDaySlots() {
        slots = new ArrayList<>();
    }

    @Override
    public void createSlots(LocalTime start, LocalTime end) {
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);

        LocalTime time = start;
        slots.add(time);

        while (time.isBefore(end)) {
            time = time.plusMinutes(30);
            slots.add(time);
        }
    }

    @Override
    public List<LocalTime> getSlots() {
        return List.copyOf(slots);
    }
}
