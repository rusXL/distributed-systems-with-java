package org.openapitools.api;

import org.openapitools.model.ErrorResponse;
import org.openapitools.service.MeetingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;

/**
 * Global exception handler for the Meeting API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MeetingService.MeetingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleMeetingNotFound(MeetingService.MeetingNotFoundException ex) {
        return new ErrorResponse().error("NotFound").message(ex.getMessage());
    }

    @ExceptionHandler(MeetingService.SlotNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleSlotNotFound(MeetingService.SlotNotFoundException ex) {
        return new ErrorResponse().error("NotFound").message(ex.getMessage());
    }

    @ExceptionHandler(MeetingService.SlotOverlapException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleSlotOverlap(MeetingService.SlotOverlapException ex) {
        return new ErrorResponse().error("Conflict").message(ex.getMessage());
    }

    @ExceptionHandler(MeetingService.InvalidSlotException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidSlot(MeetingService.InvalidSlotException ex) {
        return new ErrorResponse().error("BadRequest").message(ex.getMessage());
    }

    @ExceptionHandler(MeetingService.MeetingPublishedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleMeetingPublished(MeetingService.MeetingPublishedException ex) {
        return new ErrorResponse().error("Conflict").message(ex.getMessage());
    }

    @ExceptionHandler(MeetingService.MeetingNotPublishedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleMeetingNotPublished(MeetingService.MeetingNotPublishedException ex) {
        return new ErrorResponse().error("Conflict").message(ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst()
                .orElse("Validation error");
        return new ErrorResponse().error("BadRequest").message(message);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleConstraintViolation(ConstraintViolationException ex) {
        return new ErrorResponse().error("BadRequest").message(ex.getMessage());
    }
}
