package com.mycompany.tasktracker;

import java.time.LocalDateTime;

public class Task {
    private int id;
    private String description;
    private String status;
    private String createdAt;
    private String updatedAt;

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.status = "todo";
        this.createdAt = LocalDateTime.now().toString();
        this.updatedAt = this.createdAt;
    }

    public Task(int id, String description, String status, String createdAt, String updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now().toString();
    }

    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now().toString();
    }

    public String toJson() {
        String safeDesc = description.replace("\"", "\\\"");
        return "{\"id\":" + id
                + ",\"description\":\"" + safeDesc + "\""
                + ",\"status\":\"" + status + "\""
                + ",\"createdAt\":\"" + createdAt + "\""
                + ",\"updatedAt\":\"" + updatedAt + "\"}";
    }

    @Override
    public String toString() {
        return String.format("[%d] (%s) %s | Created: %s | Updated: %s",
                id, status, description, createdAt, updatedAt);
    }
}