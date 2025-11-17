package com.fureverfiles.service.impl;

import com.fureverfiles.model.Animal;
import com.fureverfiles.repository.AnimalRepository;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static com.fureverfiles.utils.Utils.updateIfNotBlank;
import static com.fureverfiles.utils.Utils.updateIfNotNull;

@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;

    public void createAnimal(Animal animal) throws SQLException {
        Optional<Animal> existing = animalRepository
                .findById(animal.getId());

        if (existing.isPresent()) {
            throw new SQLException("Animal already exists: "
                    + animal.getName() + " (" + animal.getSpecies() + ")");
        }

        animalRepository.save(animal);
    }

    @Override
    public void updateAnimal(Animal animal) throws SQLException {
        Animal existing = animalRepository
                .findById(animal.getId())
                .orElseThrow(() -> new SQLException("Animal not found by id: " + animal.getId()));

        // Strings: update only if not blank
        updateIfNotBlank(existing::setName, animal.getName());
        updateIfNotBlank(existing::setSpecies, animal.getSpecies());
        updateIfNotBlank(existing::setBreed, animal.getBreed());
        updateIfNotBlank(existing::setSex, animal.getSex());
        updateIfNotBlank(existing::setMedicalHistory, animal.getMedicalHistory()); //TODO need to figure out what to do about this (possibly add/append)
        updateIfNotBlank(existing::setLocation, animal.getLocation());

        // Numeric types: update only if valid (age > 0)
        if (animal.getAge() > 0) {
            existing.setAge(animal.getAge());
        }

        // BigDecimal: update only if not null
        updateIfNotNull(existing::setWeight, animal.getWeight());

        // Enums: update only if not null
        updateIfNotNull(existing::setAnimalStatus, animal.getAnimalStatus());
        updateIfNotNull(existing::setVaccinationStatus, animal.getVaccinationStatus());

        animalRepository.save(existing);
    }

    @Override
    public Animal getAnimal(Long id) throws SQLException {
        return animalRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Animal not found by id: " + id));
    }

    @Override
    public void deleteAnimal(Long id) throws SQLException {
        Animal existingAnimal = animalRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Animal not found by id: " + id));

        animalRepository.deleteById(existingAnimal.getId());
    }

    @Override
    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }
}
