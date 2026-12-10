package com.example.taskapi;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final List<Task> tasks = new CopyOnWriteArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    @GetMapping
    public List<Task> list() {
        return tasks;
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task request) {
        Task task = new Task(nextId.getAndIncrement(), request.title());
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
}
