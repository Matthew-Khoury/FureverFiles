package com.fureverfiles.repository;

import com.fureverfiles.model.Adopter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdopterRepository extends JpaRepository<Adopter,String> {

    String createAdopter(Adopter adopter);

    void updateAdopter(Adopter adopter);

    Adopter getAdopter(String adopterId);
}



