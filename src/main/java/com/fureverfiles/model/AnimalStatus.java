package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum AnimalStatus {

    AVAILABLE("Animal is available for adoption"),
    NOT_AVAILABLE("Animal is not available for adoption"),
    MEDICAL("Animal is undergoing medical treatment");

    @Getter
    private final String description;
}
