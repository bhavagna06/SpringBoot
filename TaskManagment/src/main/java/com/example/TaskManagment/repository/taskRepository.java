package com.example.TaskManagment.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.TaskManagment.entity.Task;

public interface taskRepository extends JpaRepository<Task, Long> {

    // List<Task> findAllByUsersId(long userid);

    List<Task> findAllByUserId(long userid);

    
}