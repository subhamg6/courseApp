
package com.subham.courseapp.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

 private static final Logger log =
         LoggerFactory.getLogger(GlobalExceptionHandler.class);

 @ExceptionHandler(IllegalArgumentException.class)
 public ResponseEntity<?> badRequest(Exception e) {

  log.error("Bad request: ", e);

  return ResponseEntity.badRequest().body(
          Map.of(
                  "timestamp", LocalDateTime.now(),
                  "status", 400,
                  "message", e.getMessage() == null
                          ? "Bad request" : e.getMessage()
          )
  );
 }

 @ExceptionHandler(Exception.class)
 public ResponseEntity<?> failure(Exception e) {

  log.error("Unexpected application error: ", e);

  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
          Map.of(
                  "timestamp", LocalDateTime.now(),
                  "status", 500,
                  "message", "Unexpected server error"
          )
  );
 }
}
