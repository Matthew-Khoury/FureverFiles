package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum TaskStatus {

    COMPLETED("Task completed"),
    IN_PROGRESS("Task in progress"),
    AVAILABLE("Task is available"),;

    @Getter
    private final String description;
}
