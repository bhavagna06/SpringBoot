package com.example.TaskManagment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TaskManagment.Service.taskService;
import com.example.TaskManagment.payload.TaskDto;

@RestController
@RequestMapping("/api")
public class TaskController {
    @Autowired
    private taskService taskservice;
    @PostMapping("/{userid}/task")
    public ResponseEntity<TaskDto> createTask(@PathVariable(name="userid") long userid,@RequestBody TaskDto taskdto){
        return  new ResponseEntity<>(taskservice.createTask(userid, taskdto),HttpStatus.CREATED);         
    }
    @GetMapping("/{userid}/task")
    public ResponseEntity<List<TaskDto>> getallTask(@PathVariable(name="userid") long userid){
        return  new ResponseEntity<>(taskservice.getall(userid),HttpStatus.OK);         
    }
    @GetMapping("/{userid}/task/{taskid}")
    public ResponseEntity<TaskDto> getindvTask(@PathVariable(name="userid") long userid,@PathVariable(name="taskid") long taskid){
        return  new ResponseEntity<>(taskservice.getindv(userid,taskid),HttpStatus.OK);         
    }
    @DeleteMapping("/{userid}/task/{taskid}")
    public ResponseEntity<String> deletetask(@PathVariable(name="userid") long userid,@PathVariable(name="taskid") long taskid){
        taskservice.deletetask(userid, taskid);
        return new ResponseEntity<>("task deleted",HttpStatus.OK);         
    }
}
