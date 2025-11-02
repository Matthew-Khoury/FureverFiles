package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Animal {

    @Id
    String id;

    @NotNull
    String name;

    @NotNull
    String species;

    String breed;

    @NotNull
    String sex;

    int age;

    BigDecimal weight;

    @NotNull
    AnimalStatus animalStatus;

    List<String> medicalHistory;

    VaccinationStatus vaccinationStatus;

    String location;

}
