package com.itm.space.reviewservice.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class SlotResponse {

    private UUID id;

    private UUID mentorId;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private boolean available;
}