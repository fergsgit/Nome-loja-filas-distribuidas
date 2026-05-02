package com.loja.filas.repository;

import com.loja.filas.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import jakarta.transaction.Transactional;

import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    @Transactional
    @Query(value = """
            UPDATE tasks
            SET status = 'processing',
                updated_at = NOW()
            WHERE id = (
                SELECT id
                FROM tasks
                WHERE queue_name = :queueName
                  AND status = 'pending'
                ORDER BY created_at
                LIMIT 1
                FOR UPDATE SKIP LOCKED
            )
            RETURNING *
            """, nativeQuery = true)
    Optional<Task> findAndReserveNextTask(String queueName);
}