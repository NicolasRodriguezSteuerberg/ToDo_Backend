package com.nsteuerberg.ToDo.domain.model;

import com.nsteuerberg.ToDo.domain.exceptions.InvalidCreateException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidOperationException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidUpdateException;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
public class Task {
    private Long id;
    private String title;
    private String description;
    private Instant createdAt;
    private Instant finishedAt;
    private Boolean completed;
    private Long userId;

    public Task(String title, String description, Long userId) {
        if (title == null || title.isBlank()) throw new InvalidCreateException("Can't create a task with empty title");
        if (userId == null) throw new InvalidCreateException("Can't create a task without a valid user");
        this.title = title.trim();
        this.description = description != null? description.trim(): null;
        this.completed = false;
        this.createdAt = Instant.now();
        this.userId = userId;
    }

    @Builder(builderMethodName = "rehydrateBuilder")
    private Task(Long id, String title, String description, Instant createdAt, Instant finishedAt, Boolean completed, Long userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdAt = createdAt;
        this.finishedAt = finishedAt;
        this.completed = completed;
        this.userId = userId;
    }

    public void update(String title, String description, Boolean completed) {
        if (
                (title == null || title.isBlank())
                && (description == null || description.isBlank())
                && completed == null
        ) {
            throw new InvalidUpdateException("Invalid update:: all fields are null");
        }
        if (title != null && !title.isBlank()) {
            this.title = title.trim();
        }
        if (description != null && !description.isBlank()) {
            this.description = description.trim();
        }
        if (completed != null) {
            if (completed && !this.completed) markCompleted();
            else if (!completed && this.completed) unmarkCompleted();
        }
    }

    public void markCompleted() {
        if (this.completed) throw new InvalidOperationException("Task is already completed");
        this.completed = true;
        this.finishedAt = Instant.now();
    }

    public void unmarkCompleted() {
        if (!this.completed) throw new InvalidOperationException("Task is already unfinished");
        this.completed = false;
        this.finishedAt = null;
    }
}
