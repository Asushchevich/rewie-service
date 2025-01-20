package com.itm.space.reviewservice.repository;

import com.github.database.rider.core.api.dataset.DataSet;
import com.github.database.rider.core.api.dataset.ExpectedDataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.domain.MentorEntity;
import com.itm.space.reviewservice.domain.Slot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class SlotRepositoryIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private MentorEntityRepository mentorEntityRepository;

    @Test
    @DisplayName("Тест на создание сущности Slot")
    @DataSet(value = "dataset/slot/01-slot.yml", cleanBefore = true, cleanAfter = true)
    void testCreateSlotEntity() {

        MentorEntity mentorEntity = mentorEntityRepository.findById(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")).orElse(null);

        Slot slot = Slot.builder()
                .mentorId(mentorEntity)
                .date(LocalDate.now())
                .startTime(LocalTime.now())
                .endTime(LocalTime.now().plusHours(1))
                .build();
        slotRepository.save(slot);

        Slot receivedSlot = slotRepository.findById(slot.getId()).orElse(null);

        assertThat(receivedSlot).isNotNull();
        assertThat(receivedSlot.getCreatedAt()).isNotNull();
    }

    @Test
    @DisplayName("Тест на обновление сущности Slot")
    @DataSet(value = "dataset/slot/02-slot.yml", cleanBefore = true, cleanAfter = true)
    @ExpectedDataSet(value = "dataset/slot/03-slot.yml", ignoreCols = {"updated_at"})
    void testUpdateSlotEntity() {

        Slot slot = slotRepository.findById(UUID.fromString("d9500bdc-838c-47e4-9868-b0574df62981")).orElse(null);
        assertThat(slot).isNotNull();

        slot.setStartTime(LocalTime.parse("14:00:00"));
        slot.setEndTime(LocalTime.parse("15:00:00"));
        slotRepository.save(slot);

        Slot receivedSlot = slotRepository.findById(slot.getId()).orElse(null);

        assertThat(receivedSlot).isNotNull();
        assertThat(receivedSlot.getStartTime()).isEqualTo(LocalTime.parse("14:00:00"));
        assertThat(receivedSlot.getEndTime()).isEqualTo(LocalTime.parse("15:00:00"));
        assertThat(receivedSlot.getUpdatedAt()).isNotEqualTo(slot.getUpdatedAt());
    }
}