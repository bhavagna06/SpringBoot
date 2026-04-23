package com.example.TaskManagment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.TaskManagment.Service.userService;
import com.example.TaskManagment.payload.*;
@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private userService userservice;
    
    @PostMapping("/register")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto users){
       return new ResponseEntity<>( userservice.createUser(users),HttpStatus.CREATED);

    }


	

}
