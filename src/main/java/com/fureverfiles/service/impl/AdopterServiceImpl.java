package com.fureverfiles.service.impl;

import com.fureverfiles.dao.AdopterDao;
import com.fureverfiles.model.Adopter;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdopterServiceImpl implements AdopterService {

    private final AdopterDao adopterDao;

    @Override
    public String createAdopter(Adopter adopter) {
        return adopterDao.createAdopter(adopter);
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
