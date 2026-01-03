package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class globalException {
        @ExceptionHandler(NosuchFoundsExcepttion.class)
        public ResponseEntity<ExceptionResponse> NosuchFound(NosuchFoundsExcepttion ex) {
        	    ExceptionResponse ob=new ExceptionResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
        	    return new ResponseEntity<>(ob,HttpStatus.NOT_FOUND);
        }
        @ExceptionHandler(AlreadyExistException.class)
        public ResponseEntity<ExceptionResponse>  AlreadyExstexc(AlreadyExistException ex){
        	    ExceptionResponse ob=new ExceptionResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
        	    return new ResponseEntity<>(ob,HttpStatus.CONFLICT);
        }
}
