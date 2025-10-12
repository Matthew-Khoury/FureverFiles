package com.fureverfiles.service.impl;

import com.fureverfiles.repository.AnimalRepository;
import com.fureverfiles.repository.InventoryRepository;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;
}
