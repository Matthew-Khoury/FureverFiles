package com.fureverfiles.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Session {

    String sessionId;
    StaffRole staffRole;
    boolean isActive;
}
