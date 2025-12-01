package com.students.exception;

import com.students.util.ExceptionStatus;
import com.students.dto.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(AgeNotSuitableException.class)
    public ExceptionResponse handleAgeException(AgeNotSuitableException ex){
        return new ExceptionResponse(ExceptionStatus.AGE_NOT_SUITABLE,ex.getMessage());

    }
}
