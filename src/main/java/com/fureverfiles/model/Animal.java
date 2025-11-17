package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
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
    Long id;

    String name;

    String species;

    String breed;

    String sex;

    int age;

    BigDecimal weight;

    @Enumerated(EnumType.STRING)
    AnimalStatus animalStatus;

    List<String> medicalHistory;

    @Enumerated(EnumType.STRING)
    VaccinationStatus vaccinationStatus;

    String location;

}
