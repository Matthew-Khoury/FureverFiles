package com.fureverfiles.controller;

import com.fureverfiles.model.*;
import com.fureverfiles.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/create")
    public String createTask(@RequestParam Long id,
                               @RequestParam String taskName,
                               @RequestParam String taskDescription,
                               @RequestParam LocalDate taskDueDate,
                               @RequestParam int taskStatus,
                               @RequestParam Long assigneeID) throws SQLException {

        Task task = new Task();

        task.setId(id);
        task.setTaskName(taskName);
        task.setTaskDescription(taskDescription);
        task.setTaskDueDate(taskDueDate);
        task.setStatus(TaskStatus.values()[taskStatus]);
        task.setAssigneeID(assigneeID);

        taskService.createTask(task);

        return "taskCatalog";
    }

    @PostMapping("/update")
    public String updateTask(@RequestParam Long id,
                               @RequestParam String taskName,
                               @RequestParam String taskDescription,
                               @RequestParam LocalDate taskDueDate,
                               @RequestParam int taskStatus,
                               @RequestParam Long assigneeID) throws SQLException {

        Task task = new Task();

        task.setId(id);
        task.setTaskName(taskName);
        task.setTaskDescription(taskDescription);
        task.setTaskDueDate(taskDueDate);
        task.setStatus(TaskStatus.values()[taskStatus]);
        task.setAssigneeID(assigneeID);

        taskService.updateTask(task);

        return "taskCatalog";
    }

    @ResponseBody
    @GetMapping
    public Task getTask(@RequestParam Long id) throws SQLException {
        return taskService.getTask(id);
    }

    @PostMapping("/delete")
    public String deleteAnimal(@RequestParam Long id) throws SQLException {
        taskService.deleteTask(id);
        return "taskCatalog";
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }
}
