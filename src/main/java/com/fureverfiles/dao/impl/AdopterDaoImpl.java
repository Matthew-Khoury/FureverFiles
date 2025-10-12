package com.fureverfiles.dao.impl;

import com.fureverfiles.dao.AdopterDao;
import com.fureverfiles.model.Adopter;
import org.springframework.stereotype.Repository;

@Repository
public class AdopterDaoImpl implements AdopterDao {
    @Override
    public String createAdopter(Adopter adopter) {
        return ""; // TODO implement logic
    }

    @Override
    public void updateAdopter(Adopter adopter) {
        // TODO implement logic
    }

    @Override
    public Adopter getAdopter(String adopterId) {
        return null; // TODO implement logic
    }
}
