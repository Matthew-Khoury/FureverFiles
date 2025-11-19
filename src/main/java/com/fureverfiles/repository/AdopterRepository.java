package com.fureverfiles.repository;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.repository.custom.AdopterRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface AdopterRepository extends JpaRepository<Adopter,Long>, AdopterRepositoryCustom {

    @Query("SELECT a FROM Adopter a WHERE LOWER(TRIM(a.name)) = LOWER(TRIM(:name)) OR TRIM(a.phone) = TRIM(:phone)")
    Optional<Adopter> findByNameOrPhone(@Param("name") String name, @Param("phone") String phone);

    List<Adopter> findAllByOrderByIdAsc();
}
