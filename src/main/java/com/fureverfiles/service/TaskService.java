package com.fureverfiles.service;

import com.fureverfiles.model.Task;

import java.sql.SQLException;
import java.util.List;

public interface TaskService {

    List<Task> getAllTasks();

    void createTask(Task task) throws SQLException;

    void updateTask(Task task) throws SQLException;

    Task getTask(Long id) throws SQLException;

    void deleteTask(Long id) throws SQLException;
}
