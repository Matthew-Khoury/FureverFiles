package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum VaccinationStatus {

    UP_TO_DATE("Vaccinations are up-to-date"),
    PENDING("Vaccinations are pending"),
    UNKNOWN("Vaccination status unknown");

    @Getter
    private final String description;
}
