package com.fureverfiles.service;

import com.fureverfiles.model.Staff;
import jakarta.validation.Valid;
import java.util.Optional;
import java.sql.SQLException;
import java.util.List;

public interface StaffService {

    Staff createStaff(@Valid Staff staff);

    void updateStaff(@Valid Staff staff) throws SQLException;

    Staff getStaff(@Valid Staff staff) throws SQLException;

    void deleteStaff(Long userID) throws SQLException;

    List<Staff> getAllStaff() throws SQLException;

    Optional<Staff> login(String userName, String password);
}
