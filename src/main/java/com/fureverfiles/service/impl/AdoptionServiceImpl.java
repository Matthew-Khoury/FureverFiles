package com.fureverfiles.service.impl;

import com.fureverfiles.model.Adoption;
import com.fureverfiles.repository.AdoptionRepository;
import com.fureverfiles.service.AdoptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdoptionServiceImpl implements AdoptionService {

    private final AdoptionRepository adoptionRepository;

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
        Adoption existing = adoptionRepository
                .findById(adoption.getId())
                .orElseThrow(() -> new SQLException("Adoption not found by id: " + adoption.getId()));

        // Strings: update only if not blank
        // updateIfNotBlank(existing::setName, adoption.getName());


        // Numeric types: update only if valid (age > 0)
//        if (adoption.getAge() > 0) {
//            existing.setAge(adoption.getAge());
//        }

        // BigDecimal: update only if not null
        // updateIfNotNull(existing::setWeight, adoption.getWeight());

        // Enums: update only if not null
        // updateIfNotNull(existing::setApplicationStatus, adoption.getApplicationStatus());


        adoptionRepository.save(existing);
    }

    @Override
    public Adoption getAdoption(Long id) throws SQLException {
        return adoptionRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Adoption not found by id: " + id));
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
