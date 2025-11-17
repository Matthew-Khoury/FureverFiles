package com.fureverfiles.controller;

import com.fureverfiles.model.Animal;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/animal")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @GetMapping
    public String showAnimalCatalog(Model model) {
        model.addAttribute("animals", animalService.getAllAnimals());
        model.addAttribute("animal", new Animal());
        return "animalCatalog"; // Thymeleaf template
    }

    @PostMapping("/create")
    public String createAnimal(@ModelAttribute Animal animal) throws SQLException {
        animalService.createAnimal(animal);
        return "redirect:/api/animal";
    }

    @PostMapping("/update")
    public String updateAnimal(@ModelAttribute Animal animal) throws SQLException {
        animalService.updateAnimal(animal);
        return "redirect:/api/animal";
    }

    @PostMapping("/delete")
    public String deleteAnimal(@RequestParam Long id) throws SQLException {
        animalService.deleteAnimal(id);
        return "redirect:/api/animal";
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Animal> getAllAnimals() {
        return animalService.getAllAnimals();
    }
}
