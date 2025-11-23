package com.github.auggud.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        return task;
    }
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    public Task getTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
    public boolean markTaskCompleted(int id) {
        Task task = getTaskById(id);
        if (task == null) return false;

        task.markCompleted();
        return true;
    }
    public boolean deleteTask(int id) {
        Task task = getTaskById(id);
        if (task == null) return false;

        return tasks.remove(task);
    }
}