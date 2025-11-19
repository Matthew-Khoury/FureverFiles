package com.fureverfiles.service.impl;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.repository.AdopterRepository;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static com.fureverfiles.utils.Utils.updateIfNotBlank;
import static com.fureverfiles.utils.Utils.updateIfNotNull;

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

        // Strings: update only if not blank
        updateIfNotBlank(existing::setName, adopter.getName());
        updateIfNotBlank(existing::setAddress, adopter.getAddress());
        updateIfNotBlank(existing::setEmail, adopter.getEmail());
        updateIfNotBlank(existing::setPhone, adopter.getPhone());
        updateIfNotBlank(existing::setHistoryNotes, adopter.getHistoryNotes());

        // Enums: update only if not null
        updateIfNotNull(existing::setStatus, adopter.getStatus());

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
    public List<Adopter> getAllAdopters() throws SQLException {
        return adopterRepository.findAllByOrderByIdAsc();
    }
}
