
package com.taskflow;

import com.taskflow.model.Task;
import com.taskflow.core.SchedulerEngine;
import java.time.Duration;

public class Main {

    public static void main(String[] args) {

        SchedulerEngine scheduler = new SchedulerEngine();

        Task task = new Task(
            "Test Task",
            Duration.ofSeconds(3),
            () -> System.out.println("Task eseguita!")
        );

        scheduler.addTask(task);

        scheduler.start();

        try {
            Thread.sleep(11000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        scheduler.stop();

        System.out.println("Scheduler stopped.");
    }
}
