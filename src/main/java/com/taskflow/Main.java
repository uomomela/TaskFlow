package com.taskflow;

import com.taskflow.model.Task;

public class Main {
    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("          TASKFLOW");
        System.out.println("================================");
        System.out.println("Task scheduler initialized.");
    
        Task task = new Task("Test Task", java.time.Duration.ofSeconds(5), () -> {
            System.out.println("excuting task action...");
        });
         
        try {

            System.out.println(task.getStatus());
            task.execute();
            System.out.println(task.getStatus());

        } catch(Exception e) {
            System.out.println("Error executing task: " + e.getMessage());
        }
    
    
    }
}