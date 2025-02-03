package com.itm.space.reviewservice.kafka.producer;

import com.itm.space.itmplatformcommonmodels.kafka.ReviewEvent;
import com.itm.space.reviewservice.exception.ReviewException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewProducer implements EventProducer<ReviewEvent> {

    private final KafkaTemplate<String, ReviewEvent> kafkaTemplate;

    @Value("${spring.kafka.topic.review-events}")
    private String topic;

    @Override
    public void handle(ReviewEvent event) {
        if (event == null) {
            log.error("Received a null ReviewEvent");
            throw new ReviewException("Review event must not be null", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        ProducerRecord<String, ReviewEvent> producerRecord = new ProducerRecord<>(topic,
                event.id().toString(),
                event);

        CompletableFuture<SendResult<String, ReviewEvent>> sendFuture = kafkaTemplate.send(producerRecord);

        sendFuture.whenComplete((result, exception) -> {
            if (exception != null) {
                log.error("Error sending review event: " + exception.getMessage(), exception);
            } else {
                log.info("Message sent successfully. \nTimestamp: {}", result.getRecordMetadata().timestamp());
            }
        });
        log.info("Return: {}", event.id());
    }
}