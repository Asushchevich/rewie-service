package com.itm.space.reviewservice.dto.response;

public record HttpErrorResponse(int code, String type, String message) {
}
