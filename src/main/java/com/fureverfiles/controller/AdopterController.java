package com.fureverfiles.controller;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.service.AdopterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/adopter")
@RequiredArgsConstructor
public class AdopterController {

    private final AdopterService adopterService;

    @PostMapping
    public String createAdopter(@RequestBody @Valid Adopter adopter) {
        return adopterService.createAdopter(adopter);
    }

    @PutMapping
    public void updateAdopter(@RequestBody Adopter adopter) {
        adopterService.updateAdopter(adopter);
    }

    @GetMapping("/{adopterID}")
    public Adopter getAdopter(@PathVariable("adopterID") String adopterId) {
        return adopterService.getAdopter(adopterId);
    }
}
