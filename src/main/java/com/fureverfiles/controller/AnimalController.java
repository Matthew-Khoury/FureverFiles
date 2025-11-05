package com.fureverfiles.controller;


import com.fureverfiles.model.Animal;
import com.fureverfiles.service.AnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/animal")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @ResponseBody
    @PostMapping
    public Animal createAnimal(@RequestBody @Valid Animal animal) {
        return animalService.createAnimal(animal);
    }

    @PutMapping
    public void updateAnimal(@RequestBody @Valid Animal animal) throws SQLException {
        animalService.updateAnimal(animal);
    }

    @ResponseBody
    @GetMapping
    public Animal getAnimal(@RequestBody @Valid Animal animal) throws SQLException {
        return animalService.getAnimal(animal);
    }

    @DeleteMapping
    public void deleteAnimal(@RequestBody @Valid Animal animal) throws SQLException {
        animalService.deleteAnimal(animal);
    }

    @ResponseBody
    @GetMapping("/all")
    @ResponseBody
    public List<Animal> getAllAnimals() {
        return animalService.getAllAnimals();
    }

}
