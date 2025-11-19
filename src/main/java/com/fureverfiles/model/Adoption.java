package com.fureverfiles.model;

import jakarta.persistence.*;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "adoption_id")
    Long id;

    @Column(name = "adopter_id")
    Long adopterID;

    @Column(name = "animal_id")
    Long animalID;

    @Column(name = "application_status")
    @Enumerated(EnumType.STRING)
    ApplicationStatus status;

    @Column(name = "animal_status")
    @Enumerated(EnumType.STRING)
    AnimalStatus animalStatus;

    @Column(name = "adoption_date")
    LocalDate adoptionDate;

}
