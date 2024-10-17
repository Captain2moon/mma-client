package org.helmo.mma.admin.domains.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WorkingDaySlotsTests {
    List<LocalTime> slots;

    @BeforeEach
    public void setUp() {
        this.slots = new ArrayList<>();
        slots.add(LocalTime.of(8, 0));
        slots.add(LocalTime.of(8,30));
        slots.add(LocalTime.of(9,0));
        slots.add(LocalTime.of(9,30));
        slots.add(LocalTime.of(10,0));
    }

    @Test
    public void givenStartAndEndTimes_whenCallGetSlots_thenReturnListOfSlots() {
       WorkingDaySlots workingDaySlots = new WorkingDaySlots();
       workingDaySlots.createSlots(LocalTime.of(8, 0), LocalTime.of(10,0));

       List<LocalTime> result = workingDaySlots.getSlots();

       assertEquals(slots, result);

    }
}
