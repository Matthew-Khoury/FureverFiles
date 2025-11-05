package com.fureverfiles.controller;

import com.fureverfiles.model.Staff;
import com.fureverfiles.service.StaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @ResponseBody
    @PostMapping
    public Staff createStaff(@RequestBody @Valid Staff staff) {
        return staffService.createStaff(staff);
    }

    @PutMapping
    public void updateStaff(@RequestBody @Valid Staff staff) throws SQLException {
        staffService.updateStaff(staff);
    }

    @ResponseBody
    @GetMapping
    public Staff getStaff(@RequestBody @Valid Staff staff) throws SQLException {
        return staffService.getStaff(staff);
    }

    @DeleteMapping("/{userID}")
    public void deleteStaff(@PathVariable String userID) throws SQLException {
        staffService.deleteStaff(userID);
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Staff> getAllStaff() throws SQLException {
        return staffService.getAllStaff();
    }
}
