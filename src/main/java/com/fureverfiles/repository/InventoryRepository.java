package com.fureverfiles.repository;

import com.fureverfiles.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Animal, String> {
}
