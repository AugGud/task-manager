package com.github.auggud.taskmanager;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner;
    private final TaskManager manager;

    public ConsoleUI(Scanner scanner, TaskManager manager) {
        this.scanner = scanner;
        this.manager = manager;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> completeTask();
                case 4 -> deleteTask();
                case 5 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Task Manager ---");
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Complete task");
        System.out.println("4. Delete task");
        System.out.println("5. Exit");
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private void addTask() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.println("Added: " + manager.addTask(title));
    }

    private void listTasks() {
        for (Task t : manager.getAllTasks()) {
            System.out.println(t);
        }
    }

    private void completeTask() {
        int id = readInt("Enter task ID to complete: ");
        if (manager.markTaskCompleted(id)) {
            System.out.println("Task completed.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private void deleteTask() {
        int id = readInt("Enter task ID to delete: ");
        if (manager.deleteTask(id)) {
            System.out.println("Task deleted.");
        } else {
            System.out.println("Task not found.");
        }
    }
}