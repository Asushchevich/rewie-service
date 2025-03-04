package com.itm.space.reviewservice.controller;

import com.itm.space.reviewservice.dto.response.SlotResponse;
import com.itm.space.reviewservice.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class SlotsControllerImpl implements SlotController {

    private final SlotService slotService;

    @Override
    public ResponseEntity<List<SlotResponse>> getSlotsFromMentor(Principal principal) {
        List<SlotResponse> slotResponses = slotService.availableSlots(principal);
        return ResponseEntity.ok(slotResponses);
    }
}