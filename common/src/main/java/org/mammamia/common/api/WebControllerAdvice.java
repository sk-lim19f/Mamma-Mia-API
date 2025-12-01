package org.mammamia.common.api;

import lombok.extern.slf4j.Slf4j;
import org.mammamia.common.api.dto.ErrorResponse;
import org.mammamia.common.exception.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class WebControllerAdvice {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException e) {
        log.info(e.getMessage(), e);
        return ResponseEntity
            .status(e.getHttpStatus())
            .body(ErrorResponse.from(e));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException e) {
        log.info(e.getMessage(), e);
        return ResponseEntity
            .status(e.getHttpStatus())
            .body(ErrorResponse.from(e));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        log.warn("MethodArgumentNotValidException: {}", e.getMessage());
        return ResponseEntity
            .status(e.getHttpStatus())
            .body(ErrorResponse.from(e));
    }
}
