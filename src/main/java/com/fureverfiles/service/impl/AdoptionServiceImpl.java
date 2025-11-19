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

    // To do
    public void createAdoption(Adoption adoption) throws SQLException {
        Optional<Adoption> existing = adoptionRepository
                .findById(adoption.getId());

        if (existing.isPresent()) {
            throw new SQLException("Adoption already exists: "
                    + adoption.getId() + ": Adopter " + adoption.getAdopterID() + ", Animal " +  adoption.getAnimalID());
        }

        adoptionRepository.save(adoption);
    }

    @Override
    public void updateAdoption(Adoption adoption) throws SQLException {
        Adoption existingAdoption = adoptionRepository
                .findById(adoption.getId())
                .orElseThrow(() -> new SQLException("Adoption not found by id: " + adoption.getId()));
        Animal existingAnimal = animalRepository
                .findById(adoption.getAdopterID())
                        .orElseThrow(() -> new SQLException("Animal not found by id: " + adoption.getAdopterID()));
        Adopter existingAdopter = adopterRepository
                .findById(adoption.getAnimalID())
                        .orElseThrow(() ->  new SQLException("Adopter not found by id: " + adoption.getAnimalID()));

        existingAdopter.setStatus(adoption.getStatus());
        existingAnimal.setAnimalStatus(adoption.getAnimalStatus());
        adoption.setAnimalStatus(existingAnimal.getAnimalStatus());

        if (adoption.getStatus() == ApplicationStatus.APPROVED
                && adoption.getAnimalStatus() == AnimalStatus.ADOPTED
                && existingAdoption.getStatus() != ApplicationStatus.APPROVED
                && existingAdoption.getAnimalStatus() != AnimalStatus.ADOPTED) {
            adoption.setAdoptionDate(LocalDate.now());
        }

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
        return adoptionRepository.findAll();
    }
}
