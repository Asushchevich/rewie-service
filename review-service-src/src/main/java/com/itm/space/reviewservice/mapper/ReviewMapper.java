package com.itm.space.reviewservice.mapper;

import com.itm.space.reviewservice.domain.ReviewEntity;
import com.itm.space.reviewservice.dto.response.ReviewResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(target = "mentorId", source = "entity.mentorId.id")
    @Mapping(target = "slotId", source = "entity.slotId.id")
    @Mapping(target = "date", expression = "java(java.time.LocalDateTime.now().toLocalDate())")
    @Mapping(target = "startTime", expression = "java(java.time.LocalDateTime.now().toLocalTime())")
    @Mapping(target = "endTime", expression = "java(java.time.LocalDateTime.now().toLocalTime())")
    ReviewResponse toResponse(ReviewEntity entity);
}