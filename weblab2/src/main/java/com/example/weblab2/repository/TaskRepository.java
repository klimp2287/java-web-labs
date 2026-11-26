package com.example.weblab2.repository;

import com.example.weblab2.entity.Task;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDone(boolean done);

    // Задание 8.2
    List<Task> findByTitleContainingIgnoreCase(String part);
}