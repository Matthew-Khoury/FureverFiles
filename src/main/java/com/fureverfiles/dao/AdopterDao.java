package com.fureverfiles.dao;

import com.fureverfiles.model.Adopter;

public interface AdopterDao {

    String createAdopter(Adopter adopter);

    void updateAdopter(Adopter adopter);

    Adopter getAdopter(String adopterId);
}
