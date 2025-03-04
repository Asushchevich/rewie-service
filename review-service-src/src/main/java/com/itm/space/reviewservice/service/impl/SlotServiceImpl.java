package com.itm.space.reviewservice.service.impl;

import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import com.itm.space.reviewservice.exception.SlotsNotFoundException;
import com.itm.space.reviewservice.mapper.SlotsMapper;
import com.itm.space.reviewservice.repository.SlotRepository;
import com.itm.space.reviewservice.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotsRepository;
    private final SlotsMapper slotsMapper;

    @Override
    public List<SlotResponse> availableSlots(Principal principal) {
        UUID uuid = UUID.fromString(principal.getName());
        List<Slot> slots = slotsRepository.findByMentor_Id(uuid);
        if (slots.isEmpty()) {
            throw new SlotsNotFoundException("Слотов для данного ментора не найдено");
        }

        return slots.stream()
                .map(slotsMapper::toSlotResponse)
                .collect(Collectors.toList());
    }
}