package org.openapitools.api;

import org.openapitools.model.ErrorResponse;
import org.openapitools.service.MeetingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MeetingService.NotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorResponse notFound(Exception e) {
    return new ErrorResponse().error("NotFound").message(e.getMessage());
  }

  @ExceptionHandler(MeetingService.ConflictException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ErrorResponse conflict(Exception e) {
    return new ErrorResponse().error("Conflict").message(e.getMessage());
  }

  @ExceptionHandler(MeetingService.BadRequestException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse badRequest(Exception e) {
    return new ErrorResponse().error("BadRequest").message(e.getMessage());
  }
}
