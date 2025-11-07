package com.fureverfiles.repository;

import com.fureverfiles.model.Staff;
import com.fureverfiles.repository.custom.StaffRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long>, StaffRepositoryCustom {

    @Query("SELECT s FROM Staff s WHERE s.userID = :userID OR LOWER(s.userName) = LOWER(:userName)")
    Optional<Staff> findByUserIDOrUserName(@Param("userID") Long userID, @Param("userName") String userName);

    // Needed for login because using the above w/ only one value produces an
    // error and using null in id space doesn't give the correct behavior
    @Query("SELECT s FROM Staff s WHERE LOWER(s.userName) = LOWER(:userName)")
    Optional<Staff> findByUserName(@Param("userName") String userName);
}
