package com.itm.space.reviewservice.service;

import com.itm.space.reviewservice.dto.response.SlotResponse;

import java.security.Principal;
import java.util.List;

public interface SlotService {
    List<SlotResponse> availableSlots(Principal principal);
}