
package com.taskflow.core;

import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import java.util.ArrayList;
import java.util.List;

public class SchedulerEngine {

    private List<Task> tasks;
    private boolean running = false;
    private Thread schedulerThread;

    public SchedulerEngine() {
        this.tasks = new ArrayList<>();
    }

    public boolean isRunning() {
        return running;
    }

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (tasks.contains(task)) {
            throw new IllegalArgumentException("Task already registered.");
        }

        this.tasks.add(task);
        task.scheduleNextExecution();
    }

    public void removeTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        if (!tasks.contains(task)) {
            throw new IllegalArgumentException("Task not found.");
        }

        this.tasks.remove(task);
    }

    public void start() {
        if (running) {
            throw new IllegalStateException("Scheduler is already running.");
        }

        this.running = true;

        schedulerThread = new Thread(() -> {
            System.out.println("Scheduler thread started!");

            while (running) {
                long currentTime = System.nanoTime();

                for (Task task : tasks) {
                    if (task.getStatus() == TaskStatus.SCHEDULED
                            && currentTime >= task.getNextExecutionTime()) {

                        try {
                            task.execute();
                            task.scheduleNextExecution();
                            task.setStatus(TaskStatus.SCHEDULED);

                        } catch (Exception e) {
                            System.err.println(
                                "Task execution failed: " + e.getMessage()
                            );
                        }
                    }
                }

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        schedulerThread.start();
    }

    public void stop() {
        if (!running) {
            throw new IllegalStateException("Scheduler is not running.");
        }

        this.running = false;

        if (schedulerThread != null) {
            schedulerThread.interrupt();
        }
    }
}
