package com.taskflow.core;

import com.taskflow.model.Task;
import java.util.ArrayList;
import java.util.List;

public class SchedulerEngine {

    private List<Task> tasks;
    private boolean running = false; 
    
    public SchedulerEngine() {
        this.tasks = new ArrayList<>();
    }

    public boolean isRunning() {
        return running;
    }

    public void addTask(Task task) {
        if(task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (tasks.contains(task)) {
       throw new IllegalArgumentException("Task already registered.");
        }
        this.tasks.add(task);
    }

    public void removeTask(Task task) {
        if(task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if(!tasks.contains(task)) {
            throw new IllegalArgumentException("Task not found.");
        }
        this.tasks.remove(task);
    }

    public void start() {
        if(running) {
            throw new IllegalStateException("Scheduler is already running.");
        }
        this.running = true;
    }

    public void stop() {
        if(!running) {
            throw new IllegalStateException("Scheduler is not running.");
        }
        this.running = false;
    }



}
