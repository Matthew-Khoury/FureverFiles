package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Adopter {

    String id;
    String name;
    String address;
    String email;
    String phone;
    String historyNotes;
    ApplicationStatus status;
}
