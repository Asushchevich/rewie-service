package com.itm.space.reviewservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SlotResponse {

    private UUID id;

    private UUID mentorId;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private boolean available;
}
