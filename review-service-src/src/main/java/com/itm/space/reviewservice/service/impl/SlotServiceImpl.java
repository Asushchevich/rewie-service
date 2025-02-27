package com.itm.space.reviewservice.service.impl;

import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import com.itm.space.reviewservice.exception.SlotsNotFoundException;
import com.itm.space.reviewservice.mapper.SlotsMapper;
import com.itm.space.reviewservice.repository.SlotsEntityRepository;
import com.itm.space.reviewservice.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotsEntityRepository slotsEntityRepository;
    private final SlotsMapper slotsMapper;

    @Override
    public List<SlotResponse> availableSlots() {

        List<Slot> slots = slotsEntityRepository.findAll();
        if (slots.isEmpty()) {
            throw new SlotsNotFoundException("Задача не найдена");
        }

        return slots.stream().map(slotsMapper::toSlotResponse)
                .toList();
    }
}