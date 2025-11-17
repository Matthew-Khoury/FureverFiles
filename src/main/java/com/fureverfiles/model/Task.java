package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Task {

    @Id
    Long id;

    String taskName;

    String taskDescription;

    LocalDate taskDueDate;

    @Enumerated(EnumType.STRING)
    TaskStatus status;

    Long assigneeID;

}
