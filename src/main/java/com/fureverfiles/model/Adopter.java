package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Adopter {

    @Id
    String id;

    String name;

    String address;

    String email;

    String phone;

    String historyNotes;

    ApplicationStatus status;

}
