package com.skoglund.JavaBackendUppgift.exception;

import com.skoglund.JavaBackendUppgift.dto.ApiErrorResponse;
import jakarta.persistence.ElementCollection;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MemberNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleMemberNotFound(MemberNotFoundException ex,
                                                                 HttpServletRequest r){
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(HttpStatus.NOT_FOUND.value(),
                "Not found",
                ex.getMessage(), r.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(apiErrorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(MethodArgumentNotValidException ex,
                                                                      HttpServletRequest r){
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(HttpStatus.BAD_REQUEST.value(),
                "Bad Request", "Validering av data misslyckad",
                r.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(apiErrorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleIncorrectJsonFormat(HttpMessageNotReadableException ex,
                                                                      HttpServletRequest r){
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(HttpStatus.BAD_REQUEST.value(),
                "Bad Request", "Datan i JSON filen är i fel format",
                r.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(apiErrorResponse);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDateOfBirthUniqueException(DataIntegrityViolationException ex,
                                                                             HttpServletRequest r){
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(HttpStatus.BAD_REQUEST.value(),
                "Bad Request", "Födelsedatumet finns redan registrerat i registret",
                r.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(apiErrorResponse);
    }

    @ExceptionHandler(TryingToUpdateOtherUserException.class)
    public ResponseEntity<ApiErrorResponse> handleTryingToUpdateOtherUser(TryingToUpdateOtherUserException ex,
                                                                          HttpServletRequest r){
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse(HttpStatus.FORBIDDEN.value(),
                "Access denied", "Du får endast uppdatera dina egna uppgifter",
                r.getRequestURI());
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(apiErrorResponse);
    }
}
