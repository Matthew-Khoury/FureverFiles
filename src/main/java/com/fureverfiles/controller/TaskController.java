package com.fureverfiles.controller;

import com.fureverfiles.model.*;
import com.fureverfiles.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public String showTaskList(Model model) throws SQLException {   // <-- added
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("task", new Task());
        return "taskList"; // Thymeleaf template
    }

    @PostMapping("/create")
    public String createTask(@ModelAttribute Task task) throws SQLException {
        taskService.createTask(task);
        return "redirect:/api/task";
    }

    @PostMapping("/update")
    public String updateTask(@ModelAttribute Task task) throws SQLException {
        taskService.updateTask(task);
        return "redirect:/api/task";
    }

    @PostMapping("/delete")
    public String deleteTask(@RequestParam Long id) throws SQLException {
        taskService.deleteTask(id);
        return "redirect:/api/task";
    }

    /*@ResponseBody
    @GetMapping()
    public Task getTask(@RequestParam Long id) throws SQLException {
        return taskService.getTask(id);
    } TODO: Figure this out*/

    @ResponseBody
    @GetMapping("/all")
    public List<Task> getAllTasks() throws SQLException {   // <-- added
        return taskService.getAllTasks();
    }
}
