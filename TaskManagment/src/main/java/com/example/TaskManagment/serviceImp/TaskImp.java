package com.example.TaskManagment.serviceImp;

import com.example.TaskManagment.Execption.Api;
import com.example.TaskManagment.Execption.TaskNotFound;
import com.example.TaskManagment.Execption.UserNotFound;
import com.example.TaskManagment.Service.*;
import com.example.TaskManagment.entity.Task;
import com.example.TaskManagment.entity.User;
import com.example.TaskManagment.payload.TaskDto;
import com.example.TaskManagment.repository.*;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;
@Service
public class TaskImp implements taskService  {
     @Autowired
     private ModelMapper modelMapper;

     @Autowired
     private userRepository userrepo;
     @Autowired
     private taskRepository taskrepo;

    @Override
    public TaskDto createTask(long userid, TaskDto taskDto) {
        // TODO Auto-generated method stub
       User user= userrepo.findById(userid).orElseThrow(()->new UserNotFound(String.format("User %d is not found", userid)));

        Task task=modelMapper.map(taskDto,Task.class);
        task.setUser(user);
        //After fetch set the column user from the user table
        Task savedtask=taskrepo.save(task);
        return modelMapper.map(savedtask,TaskDto.class);
    }

    @Override
    public List<TaskDto> getall(long userid) {
        // TODO Auto-generated method stub
        // User user=userrepo.findById(userid).get();
        // List<TaskDto> listtask=modelMapper(taskrepo.getReferenceById(userid),TaskDto.class);      
    userrepo.findById(userid).orElseThrow(()->new UserNotFound(String.format("User %d is not found", userid)));
     List<Task> lstask=taskrepo.findAllByUserId(userid);
     return lstask.stream().map(
        task -> modelMapper.map(task,TaskDto.class)
     ).collect(Collectors.toList());
        // return listtask;
    }

    @Override
    public TaskDto getindv(long userid,long taskid){
       User user= userrepo.findById(userid).orElseThrow(()->new UserNotFound("user not found"));
        Task task=taskrepo.findById(taskid).orElseThrow(()->new TaskNotFound("Not belong to this user"));
       
        if(user.getId()!=task.getUser().getId()){
         throw new Api("Not belong to this user");   
        }
        return modelMapper.map(task,TaskDto.class);
    }
     public void deletetask(long userid,long taskid){
       User user= userrepo.findById(userid).orElseThrow(()->new UserNotFound("user not found"));
        Task task=taskrepo.findById(taskid).orElseThrow(()->new TaskNotFound("Not belong to this user"));
       
        if(user.getId()!=task.getUser().getId()){
         throw new Api("Not belong to this user");   
        }
        taskrepo.deleteById(taskid);
    }

}
