package com.fureverfiles.service.impl;

import com.fureverfiles.repository.InventoryRepository;
import com.fureverfiles.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
}
