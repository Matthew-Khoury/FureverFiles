package com.fureverfiles.repository;

import com.fureverfiles.model.Staff;
import com.fureverfiles.repository.custom.StaffRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String>, StaffRepositoryCustom {
}
