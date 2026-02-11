package com.example.taskapi.controller;

import com.example.taskapi.model.Task;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private List<Task> tasks = new ArrayList<>();

    public TaskController() {
        // Sample tasks
        tasks.add(new Task(1L, "Complete project", "Finish the Spring Boot project", false, "HIGH", "2026-02-15"));
        tasks.add(new Task(2L, "Review code", "Code review for team members", false, "MEDIUM", "2026-02-12"));
        tasks.add(new Task(3L, "Update documentation", "Update API documentation", true, "LOW", "2026-02-10"));
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    @GetMapping("/{taskId}")
    public Task getTaskById(@PathVariable Long taskId) {
        return tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst().orElse(null);
    }

    @GetMapping("/status")
    public List<Task> getTasksByStatus(@RequestParam boolean completed) {
        return tasks.stream().filter(t -> t.isCompleted() == completed).toList();
    }

    @GetMapping("/priority/{priority}")
    public List<Task> getTasksByPriority(@PathVariable String priority) {
        return tasks.stream().filter(t -> t.getPriority().equalsIgnoreCase(priority)).toList();
    }

    @PostMapping
    public void addTask(@RequestBody Task task) {
        tasks.add(task);
    }

    @PutMapping("/{taskId}")
    public void updateTask(@PathVariable Long taskId, @RequestBody Task updatedTask) {
        tasks.replaceAll(t -> t.getTaskId().equals(taskId) ? updatedTask : t);
    }

    @PatchMapping("/{taskId}/complete")
    public void markTaskAsCompleted(@PathVariable Long taskId) {
        tasks.replaceAll(t -> {
            if (t.getTaskId().equals(taskId)) {
                t.setCompleted(true);
            }
            return t;
        });
    }

    @DeleteMapping("/{taskId}")
    public void deleteTask(@PathVariable Long taskId) {
        tasks.removeIf(t -> t.getTaskId().equals(taskId));
    }
}