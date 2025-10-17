package com.haf_dev.CRUD.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class EmailAlreadyExist extends RuntimeException{

    private String message;

    //constractor
    public EmailAlreadyExist(String message){
        super(String.format("Email already exists %s",message));
    }
    //go and implement in correct place into service layer(create user)
}
