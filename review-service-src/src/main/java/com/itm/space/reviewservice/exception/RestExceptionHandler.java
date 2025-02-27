package com.itm.space.reviewservice.exception;

import com.itm.space.reviewservice.dto.response.HttpErrorResponse;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@Slf4j
@RestControllerAdvice
public class RestExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class,
            ValidationException.class
    })
    public ResponseEntity<HttpErrorResponse> handleInvalidArgument(Exception ex) {
        log.error("400 Bad Request: {}", ex.getMessage(), ex);

        HttpStatus status = HttpStatus.BAD_REQUEST;
        HttpErrorResponse error = new HttpErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<HttpErrorResponse> handleForbidden(AccessDeniedException ex) {
        log.error("403 Access denied: {}", ex.getMessage(), ex);

        HttpStatus status = HttpStatus.FORBIDDEN;
        HttpErrorResponse error = new HttpErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, status);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ReviewNotFoundException.class)
    public ResponseEntity<HttpErrorResponse> handlePlatformException(ReviewNotFoundException ex) {
        log.error("404 Review not found: {}", ex.getMessage(), ex);

        HttpStatus status = HttpStatus.NOT_FOUND;
        HttpErrorResponse error = new HttpErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<HttpErrorResponse> handleException(Exception ex) {
        log.error("500 Server error: {}", ex.getMessage(), ex);

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        HttpErrorResponse error = new HttpErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, status);

    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(SlotsNotFoundException.class)
    public ResponseEntity<HttpErrorResponse> handleSlotsNotFoundException(SlotsNotFoundException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        HttpErrorResponse error = new HttpErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                ex.getMessage()
        );
        return new ResponseEntity<>(error, status);
    }
}