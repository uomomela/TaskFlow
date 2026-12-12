package com.taskflow.model;

@FunctionalInterface
public interface TaskAction {

    void execute() throws Exception;

}
