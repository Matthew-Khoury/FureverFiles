package com.fureverfiles.service.impl;

import com.fureverfiles.model.Task;
import com.fureverfiles.repository.TaskRepository;
import com.fureverfiles.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(Task task) throws SQLException {
        Optional<Task> existing = taskRepository.findById(task.getId());

        if (existing.isPresent()) {
            throw new SQLException("Task already exists: "
                    + task.getId() + ": " + task.getTaskDescription());
        }

        taskRepository.save(task);
    }

    @Override
    public void updateTask(Task task) throws SQLException {
        Task existing = taskRepository
                .findById(task.getId())
                .orElseThrow(() -> new SQLException("Task already exists: "
                        + task.getId() + ": " + task.getTaskDescription()));

        // Update fields
        existing.setTaskName(task.getTaskName());
        existing.setTaskDescription(task.getTaskDescription());
        existing.setTaskDueDate(task.getTaskDueDate());
        existing.setStatus(task.getStatus());
        existing.setAssigneeID(task.getAssigneeID());

        taskRepository.save(existing);
    }

    @Override
    public Task getTask(Long id) throws SQLException {
        return taskRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Task not found by id: " + id));
    }

    @Override
    public void deleteTask(Long id) throws SQLException {
        Task existingTask = taskRepository
                .findById(id)
                .orElseThrow(() -> new SQLException("Task not found by id: " + id));

        taskRepository.deleteById(existingTask.getId());
    }
}
