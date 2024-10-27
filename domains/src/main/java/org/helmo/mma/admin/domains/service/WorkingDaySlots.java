package org.helmo.mma.admin.domains.service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Classe qui crée de slots de 30 minutes entre deux date
 *
 * @author Jason Engels
 * @version 1.0
 */
public class WorkingDaySlots implements DaySlots {
    private final List<LocalTime> slots;

    /**
     * Inisialise une instance de WorkingDaySlots
     */
    public WorkingDaySlots() {
        slots = new ArrayList<>();
    }

    @Override
    public void createSlots(LocalTime start, LocalTime end) {
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);

        slots.addAll(Stream
                .iterate(start, time -> !time.isAfter(end), time -> time.plusMinutes(30))
                .toList());
    }

    @Override
    public List<LocalTime> getSlots() {
        return List.copyOf(slots);
    }
}
