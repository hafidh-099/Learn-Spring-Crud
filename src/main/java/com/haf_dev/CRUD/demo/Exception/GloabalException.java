package com.haf_dev.CRUD.demo.Exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GloabalException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    //error handling
    public ResponseEntity<CustomError> handleCustomError(UserNotFoundException userNotFoundException, WebRequest webRequest){
        //create instance of your custom error class
        CustomError customError = new CustomError(
                LocalDateTime.now(),
                userNotFoundException.getMessage(),
                webRequest.getDescription(false),
                "user not found"
        );
        return new ResponseEntity<>(customError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmailAlreadyExist.class)
    //error handling
    public ResponseEntity<CustomError> handleCustomErrorEmailAlreadyExist(EmailAlreadyExist emailAlreadyExist, WebRequest webRequest){
        //create instance of your custom error class
        CustomError customError = new CustomError(
                LocalDateTime.now(),
                emailAlreadyExist.getMessage(),
                webRequest.getDescription(false),
                "user already exist"
        );
        return new ResponseEntity<>(customError, HttpStatus.BAD_REQUEST);
    }

    //handle all other type of exception
    @ExceptionHandler(Exception.class)
    //error handling
    public ResponseEntity<CustomError> handleCustomErrorException(Exception exception, WebRequest webRequest){
        //create instance of your custom error class
        CustomError customError = new CustomError(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "Internal server error"
        );
        return new ResponseEntity<>(customError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    //handle validation

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        //we use map to handle error which take key and value
        Map<String,String> maperror = new HashMap<>();
        //return list of object
       List<ObjectError> objectErrors = ex.getBindingResult().getAllErrors();
       //now get list of all message from objectErrors
        objectErrors.forEach((e)->{
            //we must provide casting fo this
            String fieldName =((FieldError ) e).getField();
            String message = e.getDefaultMessage();
            //now add this to the map field name as key and message as value
            maperror.put(fieldName,message);
        });
        //return map to client
        return new ResponseEntity<>(maperror,HttpStatus.BAD_REQUEST);
    }
}
