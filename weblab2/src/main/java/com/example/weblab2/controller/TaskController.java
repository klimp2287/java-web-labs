package com.example.weblab2.controller;

import com.example.weblab2.dto.TaskRequest;
import com.example.weblab2.dto.TaskResponse;
import com.example.weblab2.service.TaskService;
import jakarta.servlet.ServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Задание 8.2 (обновление метода)
    @GetMapping
    public List<TaskResponse> getAll(
            @RequestParam(required = false) Boolean done,
             @RequestParam(required = false) String search) {
        return service.getAll(done, search);
    }

    @GetMapping("/{id}")
    public TaskResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable Long id,
                               @Valid @RequestBody TaskRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // Задание 8.1
    @PatchMapping("/{id}/done")
    public TaskResponse markDone(@PathVariable Long id) {
        return service.markDone(id);
    }

    // Задание 8.3
    @GetMapping("/count")
    public Map<String, Long> getCountTasks(ServletRequest servletRequest) {
        return Map.of("count", service.getCountTasks());
    }
}

