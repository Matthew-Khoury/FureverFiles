package com.fureverfiles.repository;

import com.fureverfiles.model.Staff;
import com.fureverfiles.repository.custom.StaffRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String>, StaffRepositoryCustom {

    @Query("SELECT s FROM Staff s WHERE s.userID = :userID OR LOWER(s.userName) = LOWER(:userName)")
    Optional<Staff> findByUserIDOrUserName(@Param("userID") String userID, @Param("userName") String userName);

}
