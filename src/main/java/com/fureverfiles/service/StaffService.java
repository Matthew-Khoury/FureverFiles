package com.fureverfiles.service;

import com.fureverfiles.model.Staff;

import java.util.Optional;
import java.sql.SQLException;
import java.util.List;

public interface StaffService {

    List<Staff> getAllStaff();

    void createStaff(Staff staff) throws SQLException;

    void updateStaff(Staff staff) throws SQLException;

    Staff getStaff(Long id) throws SQLException;

    void deleteStaff(Long id) throws SQLException;

    Optional<Staff> login(String userName, String password);
}
