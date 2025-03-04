package com.itm.space.reviewservice.service;

import com.itm.space.reviewservice.domain.MentorEntity;
import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import com.itm.space.reviewservice.exception.SlotsNotFoundException;
import com.itm.space.reviewservice.mapper.SlotsMapper;
import com.itm.space.reviewservice.repository.SlotRepository;
import com.itm.space.reviewservice.service.impl.SlotServiceImpl;
import com.itm.space.reviewservice.util.SecurityUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SlotServiceImplTest {

    @Mock
    private SlotRepository slotRepository;

    @Mock
    private SlotsMapper slotsMapper;

    @Mock
    private SecurityUtil securityUtil;

    @InjectMocks
    private SlotServiceImpl slotService;

    @Test
    @DisplayName("Успешный возврат списка слотов для ментора")
    void availableSlots_shouldReturnListOfSlotResponses_whenSlotsExist() {
        UUID userId = UUID.randomUUID();
        UUID id = UUID.randomUUID();
        LocalDate date = LocalDate.of(2024, 6, 12);
        LocalTime startTime = LocalTime.of(10, 0);
        LocalTime endTime = LocalTime.of(11, 0);

        MentorEntity mentorEntity = new MentorEntity();
        mentorEntity.setId(userId);

        Slot slot = new Slot();
        slot.setId(id);
        slot.setMentor(mentorEntity);
        slot.setDate(date);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);

        SlotResponse slotResponse = new SlotResponse();
        slotResponse.setId(id);
        slotResponse.setMentorId(userId);
        slotResponse.setDate(date);
        slotResponse.setStartTime(startTime);
        slotResponse.setEndTime(endTime);

        when(securityUtil.getUserId()).thenReturn(userId);
        when(slotRepository.findByMentorId(userId)).thenReturn(List.of(slot));
        when(slotsMapper.toSlotResponse(slot)).thenReturn(slotResponse);

        List<SlotResponse> result = slotService.availableSlots(mock(Principal.class));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(slotResponse, result.get(0));

        verify(slotRepository, times(1)).findByMentorId(userId);
        verify(slotsMapper, times(1)).toSlotResponse(slot);
    }

    @Test
    @DisplayName("Бросается SlotsNotFoundException, если слоты не найдены")
    void availableSlots_shouldThrowSlotsNotFoundException_whenNoSlotsExist() {
        UUID userId = UUID.randomUUID();

        // Мокаем метод getUserId() в SecurityUtil
        when(securityUtil.getUserId()).thenReturn(userId);
        when(slotRepository.findByMentorId(userId)).thenReturn(List.of());

        SlotsNotFoundException exception = assertThrows(SlotsNotFoundException.class,
                () -> slotService.availableSlots(mock(Principal.class))
        );
        assertNotNull(exception);
        assertEquals("Слотов для данного ментора не найдено", exception.getMessage());

        verify(slotRepository, times(1)).findByMentorId(userId);
        verify(slotsMapper, never()).toSlotResponse(any());
    }
}