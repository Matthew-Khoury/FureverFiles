package com.fureverfiles.service.impl;

import com.fureverfiles.repository.StaffRepository;
import com.fureverfiles.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;
}
