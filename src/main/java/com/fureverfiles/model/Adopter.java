package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Adopter {

    @Id
    Long id;

    String name;

    String address;

    String email;

    String phone;

    String historyNotes;

    ApplicationStatus status;

}
