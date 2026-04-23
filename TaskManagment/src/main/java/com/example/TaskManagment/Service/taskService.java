package com.example.TaskManagment.Service;

import java.util.List;

import com.example.TaskManagment.payload.TaskDto;

public interface taskService {
    public TaskDto createTask(long userid,TaskDto taskDto);
    public List<TaskDto> getall(long userid);
    public TaskDto getindv(long userid,long taskid);
    public void deletetask(long userid,long taskid);

}
