package com.example.TaskManagment.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TaskManagment.entity.User;
 // CRUD operation                                    //class      //data type
public interface userRepository extends JpaRepository<User, Long> {
}