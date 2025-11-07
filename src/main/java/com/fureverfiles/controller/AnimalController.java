package com.fureverfiles.controller;

import com.fureverfiles.model.AnimalStatus;
import com.fureverfiles.model.VaccinationStatus;
import com.fureverfiles.model.Animal;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Controller
@RequestMapping("/api/animal")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @PostMapping("/create")
    public String createAnimal(@RequestParam Long id,
                               @RequestParam String name,
                               @RequestParam String species,
                               @RequestParam String breed,
                               @RequestParam String sex,
                               @RequestParam int age,
                               @RequestParam BigDecimal weight,
                               @RequestParam int animalStatus,
                               @RequestParam int vaccinationStatus,
                               @RequestParam String location,
                               @RequestParam String medicalHistory) throws SQLException {
        Animal animal = new Animal();

        animal.setId(id);
        animal.setName(name);
        animal.setSpecies(species);
        animal.setBreed(breed);
        animal.setSex(sex);
        animal.setAge(age);
        animal.setWeight(weight);
        animal.setAnimalStatus(AnimalStatus.values()[animalStatus]);
        animal.setVaccinationStatus(VaccinationStatus.values()[vaccinationStatus]);
        animal.setLocation(location);
        animal.setMedicalHistory(medicalHistory != null ? Arrays.asList(medicalHistory.split(",")) : new ArrayList<>());

        animalService.createAnimal(animal);
        // refresh the page so it shows the new pet
        return "animalCatalog";
    }

    @PutMapping("/update")
    public String updateAnimal(@RequestParam Long id,
                               @RequestParam String name,
                               @RequestParam String species,
                               @RequestParam String breed,
                               @RequestParam String sex,
                               @RequestParam int age,
                               @RequestParam BigDecimal weight,
                               @RequestParam int animalStatus,
                               @RequestParam int vaccinationStatus,
                               @RequestParam String location,
                               @RequestParam String medicalHistory) throws SQLException {
        Animal animal = new Animal();

        animal.setId(id);
        animal.setName(name);
        animal.setSpecies(species);
        animal.setBreed(breed);
        animal.setSex(sex);
        animal.setAge(age);
        animal.setWeight(weight);
        animal.setAnimalStatus(AnimalStatus.values()[animalStatus]);
        animal.setVaccinationStatus(VaccinationStatus.values()[vaccinationStatus]);
        animal.setLocation(location);
        animal.setMedicalHistory(medicalHistory != null ? Arrays.asList(medicalHistory.split(",")) : new ArrayList<>());

        animalService.updateAnimal(animal);
        // refresh the page so it shows the updated pet
        return "animalCatalog";
    }

    @ResponseBody
    @GetMapping
    public Animal getAnimal(@RequestParam Long id) throws SQLException {
        return animalService.getAnimal(id);
    }

    @DeleteMapping("/delete")
    public String deleteAnimal(@RequestParam Long id) throws SQLException {
        animalService.deleteAnimal(id);
        return "animalCatalog";
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Animal> getAllAnimals() {
        return animalService.getAllAnimals();
    }

}
