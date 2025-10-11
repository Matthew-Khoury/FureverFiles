package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Animal {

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
