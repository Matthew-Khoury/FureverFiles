package com.fureverfiles.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Staff {

    @Id
    Long userID;

    String userName;

    String name;

    String email;

    String phone;

    @Enumerated(EnumType.STRING)
    StaffRole role;

    String currentAction;

    String errorMessage;

    Boolean notificationOptIn;

}
