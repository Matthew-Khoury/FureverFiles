package com.fureverfiles.service.impl;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.repository.AdopterRepository;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdopterServiceImpl implements AdopterService {

    private final AdopterRepository adopterRepository;

    @Override
    public void createAdopter(Adopter adopter) throws SQLException {
        Optional<Adopter> existing = adopterRepository
                .findById(adopter.getId());

        if (existing.isPresent()) {
            throw new SQLException("Adopter already exists: "
                    + adopter.getId() + " (" + adopter.getName() + ")");
        }

        adopterRepository.save(adopter);
    }

    @Override
    public void updateAdopter(Adopter adopter) throws SQLException {
        Adopter existing = adopterRepository
                .findById(adopter.getId())
                .orElseThrow(() -> new SQLException("Adopter not found by  id: " + adopter.getId()));

        // Update fields
        existing.setId(adopter.getId());
        existing.setName(adopter.getName());
        existing.setAddress(adopter.getAddress());
        existing.setEmail(adopter.getEmail());
        existing.setPhone(adopter.getPhone());
        existing.setHistoryNotes(adopter.getHistoryNotes());
        existing.setStatus(adopter.getStatus());

        adopterRepository.save(existing);
    }

    @Override
    public Adopter getAdopter(Adopter adopter) throws SQLException {
        return adopterRepository
                .findByNameOrPhone(adopter.getName(), adopter.getPhone())
                .orElseThrow(() -> new SQLException("Adopter not found by id: " + adopter.getId()));
    }

    @Override
    public void deleteAdopter(Long id) throws SQLException {
        Adopter existingAdopter = adopterRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Adopter not found by id: " + id));

        adopterRepository.deleteById(existingAdopter.getId());
    }

    @Override
    public List<Adopter> getAllAdopters() {
        return adopterRepository.findAll();
    }
}
