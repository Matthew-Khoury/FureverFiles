package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Adoption {

    @Id
    Long id;

    Long adopterID;

    Long animalID;

    ApplicationStatus status;

    AnimalStatus animalStatus;

    LocalDate adoptionDate;

}
