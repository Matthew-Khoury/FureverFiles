package com.fureverfiles.service.impl;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.repository.AdopterRepository;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdopterServiceImpl implements AdopterService {

    private final AdopterRepository adopterRepository;

    @Override
    public Adopter createAdopter(Adopter adopter) {
        return adopterRepository
                .findByNameOrPhone(adopter.getName(), adopter.getPhone())
                .orElseGet(() -> adopterRepository.save(adopter));
    }

    @Override
    public void updateAdopter(Adopter updatedData) throws SQLException {
        Adopter existing = adopterRepository
                .findByNameOrPhone(updatedData.getName(), updatedData.getPhone())
                .orElseThrow(() -> new SQLException("Adopter not found by name or phone"));

        // Update fields
        existing.setAddress(updatedData.getAddress());
        existing.setEmail(updatedData.getEmail());
        existing.setHistoryNotes(updatedData.getHistoryNotes());
        existing.setStatus(updatedData.getStatus());

        adopterRepository.save(existing);
    }

    @Override
    public Adopter getAdopter(Adopter adopter) throws SQLException {
        return adopterRepository
                .findByNameOrPhone(adopter.getName(), adopter.getPhone())
                .orElseThrow(() -> new SQLException("Adopter not found by name or phone"));
    }

    @Override
    public void deleteAdopter(Adopter adopter) throws SQLException {
        Adopter existingAdopter = adopterRepository
                .findByNameOrPhone(adopter.getName(), adopter.getPhone())
                .orElseThrow(() -> new SQLException("Adopter not found by name or phone"));

        adopterRepository.deleteById(existingAdopter.getId());
    }

    @Override
    public List<Adopter> getAllAdopters() {
        return adopterRepository.findAll();
    }
}
