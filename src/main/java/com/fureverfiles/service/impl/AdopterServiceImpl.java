package com.fureverfiles.service.impl;

import com.fureverfiles.repository.AdopterRepository;
import com.fureverfiles.model.Adopter;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdopterServiceImpl implements AdopterService {

    private final AdopterRepository adopterRepository;

    @Override
    public Adopter createAdopter(Adopter adopter) {
        return adopterRepository.save(adopter);
    }

    @Override
    public void updateAdopter(Adopter adopter) {
        //TODO implement

    }

    @Override
    public Adopter getAdopter(String adopterId) {
        return null; // TODO implement
    }
}
