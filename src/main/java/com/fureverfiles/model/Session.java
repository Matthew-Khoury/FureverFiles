package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Session {

    @Id
    String sessionId;

    StaffRole staffRole;

    boolean isActive;
}
