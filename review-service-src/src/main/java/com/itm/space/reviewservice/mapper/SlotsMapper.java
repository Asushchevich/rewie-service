package com.itm.space.reviewservice.mapper;

import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SlotsMapper {

    @Mapping(target = "mentorId", source = "entity.mentor.id")
    SlotResponse toSlotResponse(Slot entity);
}