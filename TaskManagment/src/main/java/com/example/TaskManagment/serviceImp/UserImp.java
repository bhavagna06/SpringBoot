package com.example.TaskManagment.serviceImp;

import com.example.TaskManagment.Service.*;
import com.example.TaskManagment.entity.User;
import com.example.TaskManagment.payload.UserDto;
import com.example.TaskManagment.repository.userRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;

@Service

public class UserImp implements userService  {
    @Autowired
    private userRepository userrepo;
    @Override
    public UserDto createUser(UserDto users) {
        // TODO Auto-generated method stub
        User user=dtotoEntity(users);//converted
       User saved_user= userrepo.save(user);  //Data base return entity
       return  Entitytodto(saved_user);                

    }
    private User dtotoEntity(UserDto usersdto){

        User users=new User();
        users.setName(usersdto.getName());
        users.setId(usersdto.getId());
        users.setEmail(usersdto.getEmail());
        users.setPassword(usersdto.getPassword());
        return users;


    }
    private UserDto Entitytodto(User users){
          UserDto user=new UserDto();
        user.setName(users.getName());
        user.setId(users.getId());
        user.setEmail(users.getEmail());
        user.setPassword(users.getPassword());
        return user;
    }

}
