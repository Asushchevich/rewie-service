package com.itm.space.reviewservice.controller;

import com.itm.space.reviewservice.dto.response.ReviewResponse;
import com.itm.space.reviewservice.service.impl.ReviewServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class ReviewControllerImpl implements ReviewController {

    private final ReviewServiceImpl reviewService;

    @Override
    public ResponseEntity<List<ReviewResponse>> getUserReviews(String status) {
        return ResponseEntity.ok(reviewService.getUserReviews(status));
    }
}