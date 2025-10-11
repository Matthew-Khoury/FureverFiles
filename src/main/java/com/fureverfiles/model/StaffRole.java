package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum StaffRole {

    MANAGER("Manager"),
    EMPLOYEE("Employee"),
    VOLUNTEER("Volunteer");

    @Getter
    private final String value;
}
