package com.itm.space.reviewservice.exception;

import lombok.Getter;

@Getter
public class ReviewNotFoundException extends RuntimeException {

    public ReviewNotFoundException(String message) {
        super(message);
    }

    public static ReviewNotFoundException reviewNotFound() {
        return new ReviewNotFoundException("Данные ревью отсутствуют в БД");
    }
}