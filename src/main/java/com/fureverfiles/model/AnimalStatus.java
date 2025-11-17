package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum AnimalStatus {

    AVAILABLE("Animal is available for adoption"),
    NOT_AVAILABLE("Animal is not available for adoption"),
    ADOPTED("Animal is not available for adoption"),
    ON_HOLD("Animal is undergoing medical treatment");

    @Getter
    private final String description;
}
