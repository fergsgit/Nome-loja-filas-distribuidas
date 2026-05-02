package com.loja.filas.service;

import com.loja.filas.model.Task;
import com.loja.filas.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(String queueName, String payload) {
        Task task = new Task();
        task.setQueueName(queueName);
        task.setPayload(payload);
        return repository.save(task);
    }

    public Optional<Task> getTaskById(UUID id) {
        if (id == null) {
            return Optional.empty();
        }
        return repository.findById(id);
    }

    public Optional<Task> getNextTask(String queueName) {
        return repository.findAndReserveNextTask(queueName);
    }

    public Optional<Task> updateStatus(UUID id, String status) {
        if (id == null) {
            return Optional.empty();
        }

        return repository.findById(id).map(task -> {
            task.setStatus(status);
            task.setUpdatedAt(LocalDateTime.now());
            return repository.save(task);
        });
    }
}