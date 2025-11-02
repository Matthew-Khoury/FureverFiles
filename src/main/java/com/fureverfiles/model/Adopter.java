package com.fureverfiles.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.lang.Nullable;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Adopter {

    @Id
    String id;

    @NotNull
    String name;

    @NotNull
    String address;

    @Size(min = 4, max = 50)
    @Nullable
    String email;

    @NotNull
    @Size(min = 10, max = 10)
    String phone;

    @Nullable
    String historyNotes;

    @NotNull
    ApplicationStatus status;

}
