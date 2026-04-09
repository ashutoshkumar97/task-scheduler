package com.taskscheduler.model;

public interface  Task<T> {
    String getTaskId();
    String getTaskName();
    int getPriority(); // higher number means higher priority
    T execute();
    TaskStatus getStatus();
    void setStatus(TaskStatus status);
    
}
