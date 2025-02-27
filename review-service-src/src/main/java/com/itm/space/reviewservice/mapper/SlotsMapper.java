package com.itm.space.reviewservice.mapper;

import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SlotsMapper {

    @Mapping(target = "mentorId", source = "entity.mentorId.id")
    @Mapping(target = "id", source = "entity.id")
    @Mapping(target = "date", source = "entity.date")
    @Mapping(target = "startTime", source = "entity.startTime")
    @Mapping(target = "endTime", source = "entity.endTime")
    SlotResponse toSlotResponse(Slot entity);
}