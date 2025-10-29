package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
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
