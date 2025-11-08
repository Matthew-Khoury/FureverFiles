package com.fureverfiles.controller;

import com.fureverfiles.model.Staff;
import com.fureverfiles.model.StaffRole;
import com.fureverfiles.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.Optional;
import java.sql.SQLException;
import java.util.List;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping("/create")
    public String createStaff(@RequestParam Long userID,
                             @RequestParam String userName,
                             @RequestParam String name,
                             @RequestParam String email,
                             @RequestParam int role,
                             @RequestParam LocalDateTime lastLogin,
                             @RequestParam String currentAction,
                             @RequestParam String errorMessage,
                             @RequestParam Boolean notificationOptIn) throws SQLException {

        Staff staff = new Staff();

        staff.setUserID(userID);
        staff.setUserName(userName);
        staff.setName(name);
        staff.setEmail(email);
        staff.setRole(StaffRole.values()[role]);
        staff.setLastLogin(lastLogin);
        staff.setCurrentAction(currentAction);
        staff.setErrorMessage(errorMessage);
        staff.setNotificationOptIn(notificationOptIn);

        staffService.createStaff(staff);

        return "staffCatalog";
    }

    @PostMapping("/update")
    public String updateStaff(@RequestParam Long userID,
                              @RequestParam String userName,
                              @RequestParam String name,
                              @RequestParam String email,
                              @RequestParam int role,
                              @RequestParam LocalDateTime lastLogin,
                              @RequestParam String currentAction,
                              @RequestParam String errorMessage,
                              @RequestParam Boolean notificationOptIn) throws SQLException {

        Staff staff = new Staff();

        staff.setUserID(userID);
        staff.setUserName(userName);
        staff.setName(name);
        staff.setEmail(email);
        staff.setRole(StaffRole.values()[role]);
        staff.setLastLogin(lastLogin);
        staff.setCurrentAction(currentAction);
        staff.setErrorMessage(errorMessage);
        staff.setNotificationOptIn(notificationOptIn);

        staffService.updateStaff(staff);

        return "staffCatalog";
    }

    @ResponseBody
    @GetMapping
    public Staff getStaff(@RequestParam Long userID) throws SQLException {
        return staffService.getStaff(userID);
    }

    @PostMapping("/delete")
    public String deleteStaff(@RequestParam Long userID) throws SQLException {
        staffService.deleteStaff(userID);
        return "staffCatalog";
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Staff> getAllStaff() {
        return staffService.getAllStaff();
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes){

        Optional<Staff> staffOpt = staffService.login(username, password);

        if (staffOpt.isPresent()) {
            Staff staff = staffOpt.get();

            // Store role and name in session
            session.setAttribute("currentUserName", staff.getName());
            session.setAttribute("currentUserRole", staff.getRole().name());

            // Success
            redirectAttributes.addFlashAttribute("flashMessage", "Welcome " + staff.getName() + "! Role: " + staff.getRole());
            redirectAttributes.addFlashAttribute("flashType", "success");
        } else {
            // Flash error message
            redirectAttributes.addFlashAttribute("flashMessage", "Invalid username or password");
            redirectAttributes.addFlashAttribute("flashType", "error");
        }

        // Redirect to home so flash messages appear and header updates
        return "redirect:/";
    }
}
