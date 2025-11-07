package com.fureverfiles.controller;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.model.ApplicationStatus;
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

    @PostMapping
    public String createAdopter(@RequestParam Long id,
                                @RequestParam String name,
                                @RequestParam String address,
                                @RequestParam String email,
                                @RequestParam String phone,
                                @RequestParam String historyNotes,
                                @RequestParam int status) throws SQLException {
        Adopter adopter = new Adopter();
        adopter.setId(id);
        adopter.setName(name);
        adopter.setAddress(address);
        adopter.setEmail(email);
        adopter.setPhone(phone);
        adopter.setHistoryNotes(historyNotes);
        adopter.setStatus(ApplicationStatus.values()[status]);

        adopterService.createAdopter(adopter);

        return "adopterCatalog"; // TODO delete this comment once the adopterCatalog is created
    }

    @PutMapping
    public void updateAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        adopterService.updateAdopter(adopter); // TODO note for myself MBK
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
