package com.fureverfiles.service;

import com.fureverfiles.model.Adopter;

import java.sql.SQLException;
import java.util.List;

public interface AdopterService {

    Adopter createAdopter(Adopter adopter) throws SQLException;

    void updateAdopter(Adopter adopter) throws SQLException;

    Adopter getAdopter(Adopter adopter) throws SQLException;

    void deleteAdopter(Adopter adopter) throws SQLException;

    List<Adopter> getAllAdopters() throws SQLException;
}
