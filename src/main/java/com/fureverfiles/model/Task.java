package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Task {

    String id;
    String taskName;
    String taskDescription;
    LocalDate taskDueDate;
    TaskStatus status;
    String assigneeID;
}
