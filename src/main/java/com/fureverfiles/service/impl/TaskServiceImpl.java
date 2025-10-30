package com.fureverfiles.service.impl;

import com.fureverfiles.repository.TaskRepository;
import com.fureverfiles.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
}
