package com.fureverfiles.repository;

import com.fureverfiles.model.Animal;
import com.fureverfiles.repository.custom.AnimalRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, String>, AnimalRepositoryCustom {

    @Query("SELECT a FROM Animal a WHERE LOWER(a.name) = LOWER(:name) AND LOWER(a.species) = LOWER(:species)")
    Optional<Animal> findByNameAndSpecies(String name, String species);

}
