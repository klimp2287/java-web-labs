package com.example.weblab2.service;

import com.example.weblab2.dto.TaskRequest;
import com.example.weblab2.dto.TaskResponse;
import com.example.weblab2.entity.Task;
import com.example.weblab2.repository.TaskRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // Задание 8.2 (обновление метода)
    public List<TaskResponse> getAll(Boolean done, String search) {
        List<Task> tasks;

        if (search != null && !search.isBlank()) {
            tasks = repository.findByTitleContainingIgnoreCase(search);
        } else if (done != null) {
            tasks = repository.findByDone(done);
        } else {
            tasks = repository.findAll();
        }
        return tasks.stream().map(this::toResponse).toList();
    }

    public TaskResponse getById(Long id) {
        return toResponse(findTask(id));
    }

    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        fill(task, request);
        return toResponse(repository.save(task));
    }

    public TaskResponse update(Long id, TaskRequest request) {
        Task task = findTask(id);
        fill(task, request);
        return toResponse(repository.save(task));
    }

    public void delete(Long id) {
        findTask(id);
        repository.deleteById(id);
    }

    // Задание 8.1
    public TaskResponse markDone(Long id) {
        Task task = findTask(id);
        task.setDone(true);
        return toResponse(repository.save(task));
    }

    // Задание 8.3
    public long getCountTasks() {
        return repository.count();
    }

    private Task findTask(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Задача с id=" + id + " не найдена"));
    }

    // Копирует данные из запроса в сущность
    private void fill(Task task, TaskRequest request) {
        task.setTitle(request.title());
        task.setPriority(request.priority());
        task.setDone(request.done());
    }

    // Превращает сущность в ответ клиенту
    private TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(),
                task.getPriority(), task.isDone());
    }
}