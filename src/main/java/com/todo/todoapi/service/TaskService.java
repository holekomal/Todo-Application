package com.todo.todoapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.todoapi.model.Task;
import com.todo.todoapi.repository.TaskRepository;

@Service
public class TaskService {
	 @Autowired
	    private TaskRepository repo;

	    public Task save(Task task) {
	        return repo.save(task);
	    }

	    public List<Task> getAll() {
	        return repo.findAll();
	    }

	    public Task getById(Long id) {
	        return repo.findById(id).orElse(null);
	    }

	    public void delete(Long id) {
	        repo.deleteById(id);
	    }

}
