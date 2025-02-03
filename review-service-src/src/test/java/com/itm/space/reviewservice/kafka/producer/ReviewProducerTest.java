package com.itm.space.reviewservice.kafka.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.itm.space.itmplatformcommonmodels.kafka.ReviewEvent;
import com.itm.space.itmplatformcommonmodels.kafka.enums.ReviewEventType;
import com.itm.space.reviewservice.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.UUID;

public class ReviewProducerTest extends BaseIntegrationTest {

    @Autowired
    private ReviewProducer reviewProducer;

    @Value("${spring.kafka.topic.review-events}")
    private String reviewEventsTopic;

    @DisplayName("Проверка на отправку ивента и получение")
    @Test
    void testProducer() throws JsonProcessingException {
        ReviewEvent event = new ReviewEvent(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                ReviewEventType.CREATED,
                LocalDateTime.now().toString(),
                LocalDateTime.now().toString(),
                "Feedback"
        );
        reviewProducer.handle(event);
        testConsumerService.consumeAndValidate(reviewEventsTopic, objectMapper.writeValueAsBytes(event));
    }
}
