package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Staff {

    @Id
    String userID;

    String userName;

    String name;

    String email;

    String phone;

    StaffRole role;

    LocalDateTime lastLogin;

    String currentAction;

    String errorMessage;

    boolean notificationOptIn;

    @ManyToOne
    @JoinColumn(name = "session_session_id")
    Session session;

}
