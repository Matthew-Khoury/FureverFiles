package com.fureverfiles.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long userID;

    @NotNull
    String userName;

    @NotNull
    String name;

    String email;

    String phone;

    @NotNull
    StaffRole role;

    LocalDateTime lastLogin;

    String currentAction;

    String errorMessage;

    boolean notificationOptIn;

    @ManyToOne
    @JoinColumn(name = "session_session_id")
    Session session;

}
