package com.fureverfiles.service.impl;

import com.fureverfiles.repository.AdoptionRepository;
import com.fureverfiles.service.AdoptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdoptionServiceImpl implements AdoptionService {

    private final AdoptionRepository adoptionRepository;
}
