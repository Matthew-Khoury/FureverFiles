package com.fureverfiles.controller;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.service.AdopterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/adopter")
@RequiredArgsConstructor
public class AdopterController {

    private final AdopterService adopterService;

    @ResponseBody
    @PostMapping
    public Adopter createAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        return adopterService.createAdopter(adopter);
    }

    @PutMapping
    public void updateAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        adopterService.updateAdopter(adopter);
    }

    @ResponseBody
    @GetMapping
    public Adopter getAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        return adopterService.getAdopter(adopter);
    }

    @DeleteMapping
    public void deleteAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        adopterService.deleteAdopter(adopter);
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Adopter> getAllAdopters() throws SQLException {
        return adopterService.getAllAdopters();
    }
}
