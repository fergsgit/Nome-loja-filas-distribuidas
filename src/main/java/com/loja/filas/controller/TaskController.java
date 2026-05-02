package com.loja.filas.controller;

import com.loja.filas.dto.CreateTaskRequest;
import com.loja.filas.dto.UpdateTaskRequest;
import com.loja.filas.model.Task;
import com.loja.filas.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request) {
        return service.createTask(
                request.getQueueName(),
                request.getPayload());
    }

    @GetMapping("/{id}")
    public Optional<Task> getTaskById(@PathVariable UUID id) {
        return service.getTaskById(id);
    }

    @GetMapping("/next/{queueName}")
    public Optional<Task> getNextTask(@PathVariable String queueName) {
        return service.getNextTask(queueName);
    }

    @PatchMapping("/{id}")
    public Optional<Task> updateStatus(
            @PathVariable UUID id,
            @RequestBody UpdateTaskRequest request) {
        return service.updateStatus(id, request.getStatus());
    }
}