package com.fureverfiles.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@SuperBuilder
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    String userID;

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
