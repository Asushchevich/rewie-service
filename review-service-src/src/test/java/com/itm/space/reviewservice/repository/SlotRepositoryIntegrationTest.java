package com.itm.space.reviewservice.repository;

import com.github.database.rider.core.api.dataset.DataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.domain.Slot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SlotRepositoryIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private SlotRepository slotRepository;

    @Test
    @DisplayName("Тест на создание сущности Slot")
    @DataSet(value = {"dataset/slot/mentor.yml"})
    void testCreateSlotEntity() {

        Slot slot = jsonParserUtil.getObjectFromJson(
                "keycloak/slot/01-slot.json",
                Slot.class
        );
        Slot savedSlot = slotRepository.save(slot);

        assertNotNull(savedSlot);
        assertNotNull(savedSlot.getCreatedAt());
    }

    @Test
    @DisplayName("Тест на обновление сущности Slot")
    @DataSet(value = {"dataset/slot/mentor.yml"}, cleanBefore = true, cleanAfter = true)
    void testUpdateSlotEntity() {

        Slot slot = jsonParserUtil.getObjectFromJson(
                "keycloak/slot/01-slot.json",
                Slot.class
        );
        Slot savedSlot = slotRepository.save(slot);

        savedSlot.setFrom(LocalTime.of(11, 0));
        savedSlot.setTo(LocalTime.of(12, 0));
        Slot updatedSlot = slotRepository.save(slot);

        assertEquals(LocalTime.of(11, 0), updatedSlot.getFrom());
        assertEquals(LocalTime.of(12, 0), updatedSlot.getTo());
        assertNotEquals(updatedSlot.getUpdatedAt(), savedSlot.getUpdatedAt());
    }
}