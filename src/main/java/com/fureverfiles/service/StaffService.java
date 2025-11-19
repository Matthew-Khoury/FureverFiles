package com.fureverfiles.service;

import com.fureverfiles.model.Staff;

import java.util.Optional;
import java.sql.SQLException;
import java.util.List;

public interface StaffService {

    List<Staff> getAllStaff() throws SQLException;

    void createStaff(Staff staff) throws SQLException;

    void updateStaff(Staff staff) throws SQLException;

    void deleteStaff(Long id) throws SQLException;

    Optional<Staff> login(String userName, String password);
}
