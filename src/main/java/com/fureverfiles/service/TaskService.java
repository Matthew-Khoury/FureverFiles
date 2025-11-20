package com.fureverfiles.service;

import com.fureverfiles.model.Task;

import java.sql.SQLException;
import java.util.List;

public interface TaskService {

    List<Task> getAllTasks() throws SQLException;

    void createTask(Task task) throws SQLException;

    void updateTask(Task task) throws SQLException;

    void deleteTask(Long id) throws SQLException;
}
