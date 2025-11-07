package com.fureverfiles.service.impl;

import com.fureverfiles.model.Animal;
import com.fureverfiles.repository.AnimalRepository;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;

    public void createAnimal(Animal animal) {
        Optional<Animal> existing = animalRepository
                .findByNameAndSpecies(animal.getName(), animal.getSpecies());

        if (existing.isPresent()) {
            throw new IllegalArgumentException("Animal already exists: "
                    + animal.getName() + " (" + animal.getSpecies() + ")");
        }

        animalRepository.save(animal);
    }

    @Override
    public void updateAnimal(Animal animal) throws SQLException {
        Animal existing = animalRepository
                .findByNameAndSpecies(animal.getName(), animal.getSpecies())
                .orElseThrow(() -> new SQLException("Animal not found!"));

        // Update fields
        existing.setName(animal.getName());
        existing.setSpecies(animal.getSpecies());
        existing.setBreed(animal.getBreed());
        existing.setSex(animal.getSex());
        existing.setAge(animal.getAge());
        existing.setWeight(animal.getWeight());
        existing.setAnimalStatus(animal.getAnimalStatus());
        existing.setMedicalHistory(animal.getMedicalHistory());
        existing.setVaccinationStatus(animal.getVaccinationStatus());
        existing.setLocation(animal.getLocation());

        animalRepository.save(existing);
    }

    @Override
    public Animal getAnimal(Animal animal) throws SQLException {
        return animalRepository
                .findByNameAndSpecies(animal.getName(), animal.getSpecies())
                .orElseThrow(() -> new SQLException("Animal Not Found!"));
    }

    @Override
    public void deleteAnimal(Animal animal) throws SQLException {
        Animal existingAnimal = animalRepository
                .findByNameAndSpecies(animal.getName(), animal.getSpecies())
                .orElseThrow(() -> new SQLException("Animal not found!"));

        animalRepository.deleteById(existingAnimal.getId());
    }

    @Override
    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }
}
