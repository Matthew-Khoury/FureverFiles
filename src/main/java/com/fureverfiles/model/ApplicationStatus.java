package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum ApplicationStatus {

    APPROVED("Application approved"),
    REJECTED("Application rejected"),
    COMPLETED("Application completed"),
    IN_PROGRESS("Application in progress");

    @Getter
    private final String description;
}
