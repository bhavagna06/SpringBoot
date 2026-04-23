package com.example.TaskManagment.payload;
import lombok.*;
@Getter
@Setter
public class UserDto {
    private long id;
    private String name;
    private String email;
    private String password;
}
