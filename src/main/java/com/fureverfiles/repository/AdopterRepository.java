package com.fureverfiles.repository;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.repository.custom.AdopterRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdopterRepository extends JpaRepository<Adopter,String>, AdopterRepositoryCustom {

    //String createAdopter(Adopter adopter);

    //void updateAdopter(Adopter adopter);

    //Adopter getAdopter(String adopterId);
}



