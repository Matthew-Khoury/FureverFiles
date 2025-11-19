package com.fureverfiles.controller;

import com.fureverfiles.model.Staff;
import com.fureverfiles.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;
import java.sql.SQLException;
import java.util.List;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @GetMapping
    public String showStaffManagement(Model model) throws SQLException {   // <-- added throws SQLException
        model.addAttribute("staffs", staffService.getAllStaff());
        model.addAttribute("staff", new Staff());
        return "staffManagement"; // Thymeleaf template
    }

    @PostMapping("/create")
    public String createStaff(@ModelAttribute Staff staff) throws SQLException {
        staffService.createStaff(staff);
        return "redirect:/api/staff";
    }

    @PostMapping("/update")
    public String updateStaff(@ModelAttribute Staff staff) throws SQLException {
        staffService.updateStaff(staff);
        return "redirect:/api/staff";
    }

    @PostMapping("/delete")
    public String deleteStaff(@RequestParam Long userID) throws SQLException {
        staffService.deleteStaff(userID);
        return "redirect:/api/staff";
    }

    /*@ResponseBody
    @GetMapping
    public Staff getStaff(@RequestParam Long userID) throws SQLException {
        return staffService.getStaff(userID);
    } TODO: Figure this out*/

    @ResponseBody
    @GetMapping("/all")
    public List<Staff> getAllStaff() throws SQLException {   // <-- added throws SQLException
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
