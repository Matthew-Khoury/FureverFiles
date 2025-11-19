package com.fureverfiles.repository;

import com.fureverfiles.model.Animal;
import com.fureverfiles.repository.custom.AnimalRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long>, AnimalRepositoryCustom {

    List<Animal> findAllByOrderByIdAsc();

}
