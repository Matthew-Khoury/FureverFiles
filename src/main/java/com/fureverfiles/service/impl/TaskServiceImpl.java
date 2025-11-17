package com.fureverfiles.service.impl;

import com.fureverfiles.model.Task;
import com.fureverfiles.repository.TaskRepository;
import com.fureverfiles.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static com.fureverfiles.utils.Utils.updateIfNotBlank;
import static com.fureverfiles.utils.Utils.updateIfNotNull;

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
                .orElseThrow(() -> new SQLException("Task not found: "
                        + task.getId() + ": " + task.getTaskDescription()));

        // Strings: update only if not blank
        updateIfNotBlank(existing::setTaskName, task.getTaskName());
        updateIfNotBlank(existing::setTaskDescription, task.getTaskDescription());

        // LocalDate: update only if not null
        updateIfNotNull(existing::setTaskDueDate, task.getTaskDueDate());

        // Enum: update only if not null
        updateIfNotNull(existing::setStatus, task.getStatus());

        // Long: update only if not null
        updateIfNotNull(existing::setAssigneeID, task.getAssigneeID());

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
