package com.itm.space.reviewservice.kafka.producer;

public interface EventProducer<T> {

    void handle(T event);
}
