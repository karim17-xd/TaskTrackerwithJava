package com.mycompany.tasktracker;

public class TaskTracker {

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        TaskManager manager = new TaskManager();
        String command = args[0];

        try {
            switch (command) {
                case "add":
                    if (args.length < 2) {
                        System.out.println("Error: Please provide a task description.");
                    } else {
                        manager.addTask(args[1]);
                    }
                    break;

                case "update":
                    if (args.length < 3) {
                        System.out.println("Error: Please provide a task ID and a new description.");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.updateTask(id, args[2]);
                    }
                    break;

                case "delete":
                    if (args.length < 2) {
                        System.out.println("Error: Please provide a task ID.");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.deleteTask(id);
                    }
                    break;

                case "mark-in-progress":
                    if (args.length < 2) {
                        System.out.println("Error: Please provide a task ID.");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.markTask(id, "in-progress");
                    }
                    break;

                case "mark-done":
                    if (args.length < 2) {
                        System.out.println("Error: Please provide a task ID.");
                    } else {
                        int id = Integer.parseInt(args[1]);
                        manager.markTask(id, "done");
                    }
                    break;

                case "list":
                    if (args.length == 1) {
                        manager.listTasks(null);
                    } else {
                        String status = args[1];
                        if (status.equals("done") || status.equals("todo") || status.equals("in-progress")) {
                            manager.listTasks(status);
                        } else {
                            System.out.println("Error: Invalid status. Use 'todo', 'in-progress', or 'done'.");
                        }
                    }
                    break;

                default:
                    System.out.println("Unknown command: " + command);
                    printUsage();
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Task ID must be a valid number.");
        }
    }

    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  add \"<description>\"");
        System.out.println("  update <id> \"<new description>\"");
        System.out.println("  delete <id>");
        System.out.println("  mark-in-progress <id>");
        System.out.println("  mark-done <id>");
        System.out.println("  list [todo|in-progress|done]");
    }
}