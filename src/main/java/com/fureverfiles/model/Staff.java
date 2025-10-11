package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Staff {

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
    Session session;

}
