package com.fureverfiles.service.impl;

import com.fureverfiles.model.Staff;
import com.fureverfiles.repository.StaffRepository;
import com.fureverfiles.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.sql.SQLException;
import java.util.List;
import static com.fureverfiles.utils.Utils.updateIfNotBlank;
import static com.fureverfiles.utils.Utils.updateIfNotNull;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;

    // Hardcoded passwords for roles
    private static final String VOLUNTEER_PASSWORD = "volunteer123";
    private static final String EMPLOYEE_PASSWORD = "employee456";
    private static final String MANAGER_PASSWORD = "manager789";

    @Override
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    public void createStaff(Staff staff) throws SQLException {
        Optional<Staff> existing = staffRepository.findById(staff.getUserID());

        if (existing.isPresent()) {
            throw new SQLException("Staff already exists: "
                    + staff.getName() + ": " + staff.getUserName());
        }

        staffRepository.save(staff);
    }

    @Override
    public void updateStaff(Staff staff) throws SQLException {
        Staff existing = staffRepository
                .findById(staff.getUserID())
                .orElseThrow(() -> new SQLException("Staff not found by userID: " + staff.getUserID()));

        // Update fields
        updateIfNotBlank(existing::setUserName, staff.getUserName());
        updateIfNotBlank(existing::setName, staff.getName());
        updateIfNotBlank(existing::setEmail, staff.getEmail());
        updateIfNotBlank(existing::setPhone, staff.getPhone());
        updateIfNotBlank(existing::setCurrentAction, staff.getCurrentAction());
        updateIfNotBlank(existing::setErrorMessage, staff.getErrorMessage());

        // Enums: update only if not null
        updateIfNotNull(existing::setRole, staff.getRole());

        // Booleans: always update
        existing.setNotificationOptIn(staff.isNotificationOptIn());

        staffRepository.save(existing);
    }

    @Override
    public Staff getStaff(Long userID) throws SQLException {
        return staffRepository
                .findById(userID)
                .orElseThrow(() -> new SQLException("Staff not found by userID: " + userID));
    }

    @Override
    public void deleteStaff(Long userID) throws SQLException {
        Staff existingStaff = staffRepository
                .findById(userID)
                .orElseThrow(() -> new SQLException("Staff not found by userID: " + userID));

        staffRepository.deleteById(existingStaff.getUserID());
    }

    @Override
    public Optional<Staff> login(String username, String password) {
        Optional<Staff> staffOpt = staffRepository.findByUserName(username);

        if (staffOpt.isEmpty()) {
            return Optional.empty(); // Username does not exist
        }

        Staff staff = staffOpt.get();

        // Check password based on role
        boolean passwordMatches = switch (staff.getRole()) {
            case VOLUNTEER -> VOLUNTEER_PASSWORD.equals(password);
            case EMPLOYEE -> EMPLOYEE_PASSWORD.equals(password);
            case MANAGER -> MANAGER_PASSWORD.equals(password);
        };

        return passwordMatches ? Optional.of(staff) : Optional.empty();
    }
}
