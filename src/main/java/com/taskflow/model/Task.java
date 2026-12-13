package com.taskflow.model;

import java.util.UUID;
import java.time.Duration;

public class Task {

    private UUID id;
    private String name;
    private Duration interval;
    private TaskStatus status;
    private TaskAction action;
    private long nextExecutionTime;

    public Task(String name, Duration interval, TaskAction action) {
        this.id = UUID.randomUUID();
            if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Task name cannot be null or empty."); 
                }
                 this.name = name;
            if(interval == null || interval.isNegative() || interval.isZero()) {
            throw new IllegalArgumentException("Interval must be a positive duration.");
                }
                 this.interval = interval;
        this.status = TaskStatus.SCHEDULED;
            if(action == null) {
            throw new IllegalArgumentException("Task action cannot be null.");
                }
                 this.action = action;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Duration getInterval() {
        return interval;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public TaskAction getAction() {
        return action;
    }

    public long getNextExecutionTime() {
        return nextExecutionTime;
    }

    public void setStatus(TaskStatus status) {
        if(status == null) {
            throw new IllegalArgumentException("Task status cannot be null.");
        }
        this.status = status;
    }

    public void execute() throws Exception {
    this.status = TaskStatus.RUNNING;

    try {
        this.action.execute();
        this.status = TaskStatus.COMPLETED;

    } catch (Exception e) {
        System.err.println("Task execution failed: " + e.getMessage());
        this.status = TaskStatus.FAILED;
        throw e;
     }
    }

    public void scheduleNextExecution() {
        this.nextExecutionTime = System.nanoTime() + interval.toNanos();
    }


}


