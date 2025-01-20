package com.itm.space.reviewservice.service;

import com.itm.space.reviewservice.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {
    List<ReviewResponse> getUserReviews(String status);
}