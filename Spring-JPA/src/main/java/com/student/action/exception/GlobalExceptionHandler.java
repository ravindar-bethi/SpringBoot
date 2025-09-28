package com.student.action.exception;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

/* This annotation tells Spring that this classs will handle exceptions globally for all controllers*/
@ControllerAdvice
public class GlobalExceptionHandler {
    //Exception Handle for StudentNotFoundException
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFoundException(StudentNotFoundException ex){
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(),
                ex.getMessage(),"Student Resource not available");
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    //Handle Generic exception
    //this one will handle specific exception line StudentNotFoundException also generic exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
/*
1.Basic exeption handling using try and catch
2.@ExceptionHandler to manage exception at the controller level
3.Creating GlobalExceptionHandler to handle exception across the entire application
4.returning custom error response in jSON format to provide more context to users
 */
