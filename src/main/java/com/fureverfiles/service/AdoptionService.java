package com.fureverfiles.service;

import com.fureverfiles.model.Adoption;

import java.sql.SQLException;
import java.util.List;

public interface AdoptionService {

    void createAdoption(Adoption adoption) throws SQLException;

    void updateAdoption(Adoption adoption) throws SQLException;


    Adoption getAdoption(Long id) throws SQLException;

    void deleteAdoption(Long adoption) throws SQLException;

    List<Adoption> getAllAdoptions() throws SQLException;
}
