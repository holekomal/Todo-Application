package com.todo.todoapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.todo.todoapi.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
