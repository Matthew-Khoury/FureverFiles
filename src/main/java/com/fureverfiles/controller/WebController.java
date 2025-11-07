package com.fureverfiles.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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
    public String logout(HttpSession session, Model model) {
        session.invalidate(); // Clear session

        model.addAttribute("flashMessage", "You have successfully logged out.");
        model.addAttribute("flashType", "success");

        return "home";
    }
    @GetMapping(value = "/error")
    public String error() {
        return "error";
    }
}