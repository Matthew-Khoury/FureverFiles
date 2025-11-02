package com.fureverfiles.service.impl;

import com.fureverfiles.model.Staff;
import com.fureverfiles.repository.StaffRepository;
import com.fureverfiles.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;

    @Override
    public Staff createStaff(Staff staff) {
        return staffRepository
                .findByUserIDOrUserName(staff.getUserID(), staff.getUserName())
                .orElseGet(() -> staffRepository.save(staff));
    }

    @Override
    public void updateStaff(Staff updatedStaff) throws SQLException {
        Staff existing = staffRepository.findById(updatedStaff.getUserID())
                .orElseThrow(() -> new SQLException("Staff with userID " + updatedStaff.getUserID() + " not found"));

        // Compare and update only changed fields
        if (!Objects.equals(existing.getUserName(), updatedStaff.getUserName())) {
            existing.setUserName(updatedStaff.getUserName());
        }
        if (!Objects.equals(existing.getName(), updatedStaff.getName())) {
            existing.setName(updatedStaff.getName());
        }
        if (!Objects.equals(existing.getEmail(), updatedStaff.getEmail())) {
            existing.setEmail(updatedStaff.getEmail());
        }
        if (!Objects.equals(existing.getPhone(), updatedStaff.getPhone())) {
            existing.setPhone(updatedStaff.getPhone());
        }
        if (existing.getRole() != updatedStaff.getRole()) {
            existing.setRole(updatedStaff.getRole());
        }
        if (!Objects.equals(existing.getLastLogin(), updatedStaff.getLastLogin())) {
            existing.setLastLogin(updatedStaff.getLastLogin());
        }
        if (!Objects.equals(existing.getCurrentAction(), updatedStaff.getCurrentAction())) {
            existing.setCurrentAction(updatedStaff.getCurrentAction());
        }
        if (!Objects.equals(existing.getErrorMessage(), updatedStaff.getErrorMessage())) {
            existing.setErrorMessage(updatedStaff.getErrorMessage());
        }
        if (existing.isNotificationOptIn() != updatedStaff.isNotificationOptIn()) {
            existing.setNotificationOptIn(updatedStaff.isNotificationOptIn());
        }
        if (!Objects.equals(existing.getSession(), updatedStaff.getSession())) {
            existing.setSession(updatedStaff.getSession());
        }

        staffRepository.save(existing);
    }

    @Override
    public Staff getStaff(Staff staff) throws SQLException {
        return staffRepository
                .findByUserIDOrUserName(staff.getUserID(), staff.getUserName())
                .orElseThrow(() -> new SQLException("Staff with userID " + staff.getUserID() + " not found"));
    }

    @Override
    public void deleteStaff(String userID) throws SQLException {
        if (!staffRepository.existsById(userID)) {
            throw new SQLException("Staff with userID " + userID + " not found.");
        }
        staffRepository.deleteById(userID);
    }


    @Override
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }
}
