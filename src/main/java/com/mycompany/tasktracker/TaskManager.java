package com.mycompany.tasktracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private static final Path FILE_PATH = Path.of("tasks.json");
    private List<Task> tasks;

    public TaskManager() {
        this.tasks = loadTasks();
    }

    public void addTask(String description) {
        int newId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
        Task newTask = new Task(newId, description);
        tasks.add(newTask);
        saveTasks();
        System.out.println("Task added successfully (ID: " + newId + ")");
    }

    public void updateTask(int id, String newDescription) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + " not found.");
            return;
        }
        task.setDescription(newDescription);
        saveTasks();
        System.out.println("Task " + id + " updated successfully.");
    }

    public void deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + " not found.");
            return;
        }
        tasks.remove(task);
        saveTasks();
        System.out.println("Task " + id + " deleted successfully.");
    }

    public void markTask(int id, String status) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + " not found.");
            return;
        }
        task.setStatus(status);
        saveTasks();
        System.out.println("Task " + id + " marked as " + status + ".");
    }

    public void listTasks(String statusFilter) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        boolean found = false;
        for (Task task : tasks) {
            if (statusFilter == null || task.getStatus().equalsIgnoreCase(statusFilter)) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with status: " + statusFilter);
        }
    }

    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    private void saveTasks() {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < tasks.size(); i++) {
            sb.append("  ").append(tasks.get(i).toJson());
            if (i < tasks.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("]");

        try {
            Files.writeString(FILE_PATH, sb.toString());
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    private List<Task> loadTasks() {
        List<Task> loadedTasks = new ArrayList<>();

        if (!Files.exists(FILE_PATH)) {
            return loadedTasks;
        }

        try {
            String content = Files.readString(FILE_PATH).trim();
            if (content.isEmpty() || content.equals("[]")) {
                return loadedTasks;
            }

            content = content.substring(1, content.length() - 1).trim();
            String[] taskStrings = content.split("(?<=\\}),\\s*(?=\\{)");

            for (String taskJson : taskStrings) {
                Task task = parseTask(taskJson.trim());
                if (task != null) {
                    loadedTasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }

        return loadedTasks;
    }

    private Task parseTask(String json) {
        try {
            int id = Integer.parseInt(extractValue(json, "id"));
            String description = extractValue(json, "description").replace("\\\"", "\"");
            String status = extractValue(json, "status");
            String createdAt = extractValue(json, "createdAt");
            String updatedAt = extractValue(json, "updatedAt");
            return new Task(id, description, status, createdAt, updatedAt);
        } catch (Exception e) {
            return null;
        }
    }

    private String extractValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int startIndex = json.indexOf(searchKey) + searchKey.length();

        if (json.charAt(startIndex) == '"') {
            startIndex++;
            int endIndex = startIndex;
            while (endIndex < json.length()) {
                if (json.charAt(endIndex) == '"' && json.charAt(endIndex - 1) != '\\') {
                    break;
                }
                endIndex++;
            }
            return json.substring(startIndex, endIndex);
        } else {
            int endIndex = json.indexOf(",", startIndex);
            if (endIndex == -1) {
                endIndex = json.indexOf("}", startIndex);
            }
            return json.substring(startIndex, endIndex).trim();
        }
    }
}