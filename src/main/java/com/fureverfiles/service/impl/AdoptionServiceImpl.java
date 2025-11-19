package com.fureverfiles.service.impl;

import com.fureverfiles.model.*;
import com.fureverfiles.repository.AdopterRepository;
import com.fureverfiles.repository.AdoptionRepository;
import com.fureverfiles.repository.AnimalRepository;
import com.fureverfiles.service.AdoptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdoptionServiceImpl implements AdoptionService {

    private final AdoptionRepository adoptionRepository;
    private final AnimalRepository animalRepository;
    private final AdopterRepository adopterRepository;

    public void createAdoption(Adoption adoption) throws SQLException {
        Optional<Adoption> existing = adoptionRepository
                .findById(adoption.getId());

        if (existing.isPresent()) {
            throw new SQLException("Adoption already exists: "
                    + adoption.getId() + ": Adopter " + adoption.getAdopterID() + ", Animal " +  adoption.getAnimalID());
        }

        // Look up the animal by ID
        Animal animal = animalRepository.findById(adoption.getAnimalID())
                .orElseThrow(() -> new SQLException("Animal not found: " + adoption.getAnimalID()));

        // Look up the adopter by ID
        Adopter adopter = adopterRepository
                .findById(adoption.getAdopterID())
                .orElseThrow(() ->  new SQLException("Adopter not found by id: " + adoption.getAdopterID()));

        // Set adoption date and change animal status if the application is approved
        if (adoption.getStatus() == ApplicationStatus.APPROVED) {
            animal.setAnimalStatus(AnimalStatus.ADOPTED);
            adoption.setAdoptionDate(LocalDate.now());
        }
        // Set change animal status to not available if the application status is completed
        else if (adoption.getStatus() == ApplicationStatus.COMPLETED) {
            animal.setAnimalStatus(AnimalStatus.NOT_AVAILABLE);
        }
        // Set animal status to available if application is rejected
        else if (adoption.getStatus() == ApplicationStatus.REJECTED) {
            animal.setAnimalStatus(AnimalStatus.AVAILABLE);
        }

        // Set the animalStatus to match the animal's
        adoption.setAnimalStatus(animal.getAnimalStatus());

        // Set the adopter status to
        adopter.setStatus(adoption.getStatus());

        adoptionRepository.save(adoption);
    }

    @Override
    public void updateAdoption(Adoption adoption) throws SQLException {
        Adoption existingAdoption = adoptionRepository
                .findById(adoption.getId())
                .orElseThrow(() -> new SQLException("Adoption not found by id: " + adoption.getId()));
        Animal existingAnimal = animalRepository
                .findById(adoption.getAnimalID())
                        .orElseThrow(() -> new SQLException("Animal not found by id: " + adoption.getAdopterID()));
        Adopter existingAdopter = adopterRepository
                .findById(adoption.getAdopterID())
                        .orElseThrow(() ->  new SQLException("Adopter not found by id: " + adoption.getAnimalID()));

        // Update adopter's status to match adoption update
        existingAdopter.setStatus(adoption.getStatus());

        // Set adoption date and change animal status if the application is approved
        if (adoption.getStatus() == ApplicationStatus.APPROVED) {
            existingAnimal.setAnimalStatus(AnimalStatus.ADOPTED);
            adoption.setAdoptionDate(LocalDate.now());
        }
        // Set animal status to available if application is rejected
        else if (adoption.getStatus() == ApplicationStatus.REJECTED) {
            existingAnimal.setAnimalStatus(AnimalStatus.AVAILABLE);
        }
        // Set animal status to not available if application is completed
        else if (adoption.getStatus() == ApplicationStatus.COMPLETED) {
            existingAnimal.setAnimalStatus(AnimalStatus.NOT_AVAILABLE);
        }

        // Update adoption's animalStatus to match animal's
        adoption.setAnimalStatus(existingAnimal.getAnimalStatus());


        adoptionRepository.save(adoption);
        adopterRepository.save(existingAdopter);
        animalRepository.save(existingAnimal);
    }

    @Override
    public void deleteAdoption(Long id) throws SQLException {
        Adoption existingAdoption = adoptionRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Adoption not found by id: " + id));

        adoptionRepository.deleteById(existingAdoption.getId());
    }

    @Override
    public List<Adoption> getAllAdoptions() {
        return adoptionRepository.findAllByOrderByIdAsc();
    }
}
