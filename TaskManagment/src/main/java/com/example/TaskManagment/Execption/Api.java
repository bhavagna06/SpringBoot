package com.example.TaskManagment.Execption;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class Api extends RuntimeException {
    private String message;
    public Api(String message){
    super(message);
    this.message=message;
    }

}
