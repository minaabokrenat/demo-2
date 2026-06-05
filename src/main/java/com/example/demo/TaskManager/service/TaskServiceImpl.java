package com.example.demo.TaskManager.service;
import com.example.demo.TaskManager.model.Task;
import com.example.demo.TaskManager.model.TaskPriority;
import com.example.demo.TaskManager.model.TaskStatus;
import com.example.demo.TaskManager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) {
        this.repo = repo;
    }

    @Override
    public Task create(Task task) {
        if (task.getStatus() == null) task.setStatus(TaskStatus.TODO);
        if (task.getPriority() == null) task.setPriority(TaskPriority.MEDIUM);
        return repo.save(task);
    }

    @Override
    public Task update(Long id, Task task) {
        Task existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());
        existing.setPriority(task.getPriority());
        existing.setDueDate(task.getDueDate());
        return repo.save(existing);
    }



    @Override
    public void delete(Long id) {
        Task existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
        repo.delete(existing);
    }


    @Override
    public Task getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
    }

    @Override
    public List<Task> search(TaskStatus status, TaskPriority priority, String q) {
        boolean hasStatus = status != null;
        boolean hasPriority = priority != null;
        boolean hasQ = q != null && !q.trim().isEmpty();

        if (hasStatus && hasPriority && hasQ) {
            return repo.findByStatusAndPriorityAndTitleContainingIgnoreCase(status, priority, q.trim());
        }
        if (hasStatus && hasPriority) {
            return repo.findByStatusAndPriority(status, priority);
        }
        if (hasStatus && hasQ) {
            return repo.findByStatusAndTitleContainingIgnoreCase(status, q.trim());
        }
        if (hasPriority && hasQ) {
            return repo.findByPriorityAndTitleContainingIgnoreCase(priority, q.trim());
        }
        if (hasStatus) return repo.findByStatus(status);
        if (hasPriority) return repo.findByPriority(priority);
        if (hasQ) return repo.findByTitleContainingIgnoreCase(q.trim());

        return repo.findAll();
    }
}
