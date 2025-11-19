package com.fureverfiles.repository;

import com.fureverfiles.model.Adoption;
import com.fureverfiles.repository.custom.AdoptionRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdoptionRepository extends JpaRepository<Adoption, Long>, AdoptionRepositoryCustom {

    List<Adoption> findAllByOrderByIdAsc();

}