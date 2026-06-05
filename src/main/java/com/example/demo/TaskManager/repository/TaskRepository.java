package com.example.demo.TaskManager.repository;
import com.example.demo.TaskManager.model.Task;
import com.example.demo.TaskManager.model.TaskPriority;
import com.example.demo.TaskManager.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTitleContainingIgnoreCase(String q);
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);
    List<Task> findByStatusAndTitleContainingIgnoreCase(TaskStatus status, String q);
    List<Task> findByPriorityAndTitleContainingIgnoreCase(TaskPriority priority, String q);

    List<Task> findByStatusAndPriorityAndTitleContainingIgnoreCase(TaskStatus status, TaskPriority priority, String q);
}
