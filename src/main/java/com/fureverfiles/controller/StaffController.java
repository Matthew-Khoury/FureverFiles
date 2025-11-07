package com.fureverfiles.controller;

import com.fureverfiles.model.Staff;
import com.fureverfiles.service.StaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import java.sql.SQLException;
import java.util.List;
import org.springframework.ui.Model;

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
    public void deleteStaff(@PathVariable Long userID) throws SQLException {
        staffService.deleteStaff(userID);
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Staff> getAllStaff() throws SQLException {
        return staffService.getAllStaff();
    }
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        Optional<Staff> staffOpt = staffService.login(username, password);

        if (staffOpt.isPresent()) {
            Staff staff = staffOpt.get();

            // Store role and name in session
            session.setAttribute("currentUserName", staff.getName());
            session.setAttribute("currentUserRole", staff.getRole().name());

            // Success

            model.addAttribute("flashMessage", "Welcome " + staff.getName() + "! Role: " + staff.getRole());
            model.addAttribute("flashType", "success");
            model.addAttribute("currentUserRole", session.getAttribute("currentUserRole"));
        }
        else {
            // Error
            model.addAttribute("flashMessage", "Invalid username or password");
            model.addAttribute("flashType", "error");
        }
        return "home";
    }
}
