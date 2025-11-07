package com.fureverfiles.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WebController {
    @GetMapping(value = "/")
    public String home() {
        return "home";
    }

    @GetMapping(value = "/animalCatalog")
    public String animalCatalog() {
        return "animalCatalog";
    }

    @GetMapping(value = "/taskList")
    public String taskList() {
        return "taskList";
    }

    @GetMapping(value = "/staffManagement")
    public String staffManagement() {
        return "staffManagement";
    }
    @GetMapping(value = "/adopterManagement")
    public String adopterManagement() {
        return "adopterManagement";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate(); // Clear session

        // Add a flash message for logout
        redirectAttributes.addFlashAttribute("flashMessage", "You have successfully logged out.");
        redirectAttributes.addFlashAttribute("flashType", "success");

        return "redirect:/";
    }
    @GetMapping(value = "/error")
    public String error() {
        return "error";
    }
}