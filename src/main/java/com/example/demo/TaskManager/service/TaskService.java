package com.example.demo.TaskManager.service;
import com.example.demo.TaskManager.model.Task;
import com.example.demo.TaskManager.model.TaskPriority;
import com.example.demo.TaskManager.model.TaskStatus;
import java.util.List;

public interface TaskService {

  Task create(Task task);
  Task update(Long id, Task task);
    void delete(Long id);
  Task getById(Long id);

    List<Task> search(TaskStatus status, TaskPriority priority, String q);
}
