package com.itm.space.reviewservice.repository;

import com.github.database.rider.core.api.dataset.DataSet;
import com.github.database.rider.core.api.dataset.ExpectedDataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.domain.MentorEntity;
import com.itm.space.reviewservice.domain.ReviewEntity;
import com.itm.space.reviewservice.domain.Slot;
import com.itm.space.reviewservice.domain.enums.ReviewStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ReviewEntityRepositoryIntegrationTests extends BaseIntegrationTest {

    @Autowired
    private ReviewEntityRepository reviewEntityRepository;

    @Autowired
    private MentorEntityRepository mentorEntityRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Test
    @DisplayName("Тест на создание сущности Review")
    @DataSet(value = "dataset/review/01-review.yml", cleanBefore = true, cleanAfter = true)
    @ExpectedDataSet(value = "dataset/review/02-review.yml", ignoreCols = {"id", "created_at", "updated_at"})
    public void givenCreatedEntity_whenGetById_thenGetCreatedReview() {

        MentorEntity mentorEntity = mentorEntityRepository.findById(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")).orElse(null);

        Slot slot = slotRepository.findById(UUID.fromString("d9500bdc-838c-47e4-9868-b0574df62981")).orElse(null);

        ReviewEntity reviewEntity = ReviewEntity.builder().
                user_id(UUID.fromString("01a6a461-ea39-4f7b-b689-93a0ed7eec81"))
                .mentor_id(mentorEntity)
                .topic_id(UUID.fromString("f439d15d-1912-42cb-8f71-d777fad96f82"))
                .slot_id(slot)
                .status(ReviewStatus.CREATED)
                .feedback("test")
                .build();
        reviewEntityRepository.save(reviewEntity);

        ReviewEntity receivedReviewEntity = reviewEntityRepository.findById(reviewEntity.getId()).orElse(null);

        assertThat(receivedReviewEntity).isNotNull();
        assertThat(receivedReviewEntity.getStatus()).isEqualTo(reviewEntity.getStatus());
        assertThat(receivedReviewEntity.getFeedback()).isEqualTo(reviewEntity.getFeedback());
        assertThat(receivedReviewEntity.getCreated_at()).isNotNull();
    }

    @Test
    @DisplayName("Тест на обновление сущности Review")
    @DataSet(value = "dataset/review/02-review.yml", cleanBefore = true, cleanAfter = true)
    @ExpectedDataSet(value = "dataset/review/03-review.yml", ignoreCols = {"id", "created_at", "updated_at"})
    public void givenUpdatedEntity_whenGetById_thenGetUpdatedReview() {

        ReviewEntity reviewEntity = reviewEntityRepository.findById(UUID.fromString("1a52748c-095b-4d08-9f7e-11b13481d5f2")).orElse(null);

        reviewEntity.setFeedback("test2");
        reviewEntityRepository.save(reviewEntity);

        ReviewEntity receivedReview = reviewEntityRepository.findById(reviewEntity.getId()).orElse(null);

        assertThat(receivedReview).isNotNull();
        assertThat(receivedReview.getFeedback()).isEqualTo("test2");
        assertThat(receivedReview.getUpdated_at()).isNotEqualTo(reviewEntity.getUpdated_at());
    }
}
