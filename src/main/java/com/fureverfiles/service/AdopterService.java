package com.fureverfiles.service;

import com.fureverfiles.model.Adopter;

public interface AdopterService {

    String createAdopter(Adopter adopter);

    void updateAdopter(Adopter adopter);

    Adopter getAdopter(String adopterId);

}
