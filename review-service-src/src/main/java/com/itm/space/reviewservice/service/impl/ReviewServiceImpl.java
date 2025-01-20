package com.itm.space.reviewservice.service.impl;

import com.itm.space.reviewservice.domain.ReviewEntity;
import com.itm.space.reviewservice.domain.enums.ReviewStatus;
import com.itm.space.reviewservice.dto.response.ReviewResponse;
import com.itm.space.reviewservice.exception.ReviewNotFoundException;
import com.itm.space.reviewservice.mapper.ReviewMapper;
import com.itm.space.reviewservice.repository.ReviewEntityRepository;
import com.itm.space.reviewservice.service.ReviewService;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewEntityRepository reviewRepository;
    private final ReviewMapper reviewMapper;

    public List<ReviewResponse> getUserReviews(String status) {
        List<ReviewEntity> entities;
        try {
            if (status != null) {
                ReviewStatus statusEnum = ReviewStatus.valueOf(status.toUpperCase());
                entities = reviewRepository.findByStatus(statusEnum);
            } else {
                entities = reviewRepository.findAll();
            }
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Некорректный статус " + status);
        }

        if (entities.isEmpty()) {
            throw ReviewNotFoundException.reviewNotFound();
        }

        return entities.stream()
                .map(reviewMapper::toResponse)
                .collect(Collectors.toList());
    }
}