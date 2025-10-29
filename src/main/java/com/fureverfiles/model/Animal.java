package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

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

    String name;

    String species;

    String breed;

    String sex;

    int age;

    BigDecimal weight;

    AnimalStatus animalStatus;

    List<String> medicalHistory;

    VaccinationStatus vaccinationStatus;

    String location;

}
