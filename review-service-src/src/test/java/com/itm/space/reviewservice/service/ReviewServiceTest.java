package com.itm.space.reviewservice.service;

import com.itm.space.reviewservice.BaseUnitTest;
import com.itm.space.reviewservice.domain.MentorEntity;
import com.itm.space.reviewservice.domain.ReviewEntity;
import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.domain.enums.ReviewStatus;
import com.itm.space.reviewservice.dto.response.ReviewResponse;
import com.itm.space.reviewservice.exception.ReviewNotFoundException;
import com.itm.space.reviewservice.mapper.ReviewMapper;
import com.itm.space.reviewservice.repository.ReviewEntityRepository;
import com.itm.space.reviewservice.service.impl.ReviewServiceImpl;
import jakarta.validation.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class ReviewServiceTest extends BaseUnitTest {

    @Mock
    private ReviewEntityRepository reviewRepository;

    @Mock
    private ReviewMapper reviewMapper;

    @Mock
    private MentorEntity mentorEntity;

    @Mock
    private Slot slot;

    @InjectMocks
    private ReviewServiceImpl reviewService;

    @Test
    @DisplayName("Возврат списка ревью для валидного статуса")
    void getUserReviewsWithStatus() {

        String status = "CREATED";
        ReviewStatus statusEnum = ReviewStatus.CREATED;

        ReviewEntity entity = ReviewEntity.builder()
                .id(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .mentorId(mentorEntity)
                .topicId(UUID.randomUUID())
                .slotId(slot)
                .status(statusEnum)
                .feedback("Feedback")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        ReviewResponse response = new ReviewResponse(
                entity.getId(),
                entity.getUserId(),
                entity.getMentorId().getId(),
                entity.getSlotId().getId(),
                entity.getTopicId(),
                LocalDate.now(),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                entity.getStatus().toString(),
                entity.getFeedback()
        );

        when(reviewRepository.findByStatus(statusEnum)).thenReturn(List.of(entity));
        when(reviewMapper.toResponse(entity)).thenReturn(response);

        List<ReviewResponse> result = reviewService.getUserReviews(status);

        assertThat(result).hasSize(1).contains(response);
        verify(reviewRepository, times(1)).findByStatus(statusEnum);
        verify(reviewMapper, times(1)).toResponse(entity);
    }

    @Test
    @DisplayName("Возврат всех ревью, если статус не передан")
    void getUserReviewsWithoutStatus() {

        ReviewEntity entity1 = ReviewEntity.builder()
                .id(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .mentorId(mentorEntity)
                .topicId(UUID.randomUUID())
                .slotId(slot)
                .status(ReviewStatus.CREATED)
                .feedback("Feedback 1")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        ReviewEntity entity2 = ReviewEntity.builder()
                .id(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .mentorId(mentorEntity)
                .topicId(UUID.randomUUID())
                .slotId(slot)
                .status(ReviewStatus.COMPLETED)
                .feedback("Feedback 2")
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        ReviewResponse response1 = new ReviewResponse(
                entity1.getId(),
                entity1.getUserId(),
                entity1.getMentorId().getId(),
                entity1.getSlotId().getId(),
                entity1.getTopicId(),
                LocalDate.now(),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                entity1.getStatus().toString(),
                entity1.getFeedback()
        );

        ReviewResponse response2 = new ReviewResponse(
                entity2.getId(),
                entity2.getUserId(),
                entity2.getMentorId().getId(),
                entity2.getSlotId().getId(),
                entity2.getTopicId(),
                LocalDate.now(),
                LocalTime.of(12, 0),
                LocalTime.of(13, 0),
                entity2.getStatus().toString(),
                entity2.getFeedback()
        );

        when(reviewRepository.findAll()).thenReturn(List.of(entity1, entity2));
        when(reviewMapper.toResponse(entity1)).thenReturn(response1);
        when(reviewMapper.toResponse(entity2)).thenReturn(response2);

        List<ReviewResponse> result = reviewService.getUserReviews(null);

        assertThat(result).hasSize(2).contains(response1, response2);
        verify(reviewRepository, times(1)).findAll();
        verify(reviewMapper, times(1)).toResponse(entity1);
        verify(reviewMapper, times(1)).toResponse(entity2);
    }

    @Test
    @DisplayName("Бросается ValidationException при некорректном статусе")
    void getUserReviewsWithInvalidStatus() {

        String invalidStatus = "INVALID";

        assertThatThrownBy(() -> reviewService.getUserReviews(invalidStatus))
                .isInstanceOf(ValidationException.class)
                .hasMessageContaining("Некорректный статус " + invalidStatus);

        verifyNoInteractions(reviewRepository);
        verifyNoInteractions(reviewMapper);
    }

    @Test
    @DisplayName("Бросается ReviewNotFoundException, если ревью не найдены")
    void getUserReviewsEmpty() {

        String status = "COMPLETED";
        ReviewStatus statusEnum = ReviewStatus.COMPLETED;

        when(reviewRepository.findByStatus(statusEnum)).thenReturn(List.of());

        assertThatThrownBy(() -> reviewService.getUserReviews(status))
                .isInstanceOf(ReviewNotFoundException.class)
                .hasMessageContaining("Данные ревью отсутствуют в БД");

        verify(reviewRepository, times(1)).findByStatus(statusEnum);
        verifyNoInteractions(reviewMapper);
    }

}