package com.itm.space.reviewservice.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "slot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Slot extends BaseEntity{

    @Column(name = "mentor_id", nullable = false)
    private UUID mentorId;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "\"from\"", nullable = false)
    private LocalTime from;

    @Column(name = "\"to\"", nullable = false)
    private LocalTime to;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}