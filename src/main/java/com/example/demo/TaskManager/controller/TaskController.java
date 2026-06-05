package com.example.demo.TaskManager.controller;
import com.example.demo.TaskManager.model.Task;
import com.example.demo.TaskManager.model.TaskPriority;
import com.example.demo.TaskManager.model.TaskStatus;
import com.example.demo.TaskManager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // GET /api/tasks?status=TODO&priority=HIGH&q=study
    @GetMapping
    public List<Task> list(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority,
            @RequestParam(required = false) String q
    ) {
        return service.search(status, priority, q);
    }
    @GetMapping("/{id}")
    public Task get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Task create(@RequestBody Task task) {

        return service.create(task);
    }
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return service.update(id, task);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
