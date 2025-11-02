package com.fureverfiles.service;

import com.fureverfiles.model.Animal;
import java.sql.SQLException;
import java.util.List;

public interface AnimalService {

    Animal createAnimal(Animal animal);

    void updateAnimal(Animal animal) throws SQLException;

    Animal getAnimal(Animal animal) throws SQLException;

    void deleteAnimal(Animal animal) throws SQLException;

    List<Animal> getAllAnimals();
}
