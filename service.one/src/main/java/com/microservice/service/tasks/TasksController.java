package com.microservice.service.tasks;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    private final TaskRepository taskRepository;

    public TasksController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping
    public ResponseEntity<TaskEntity> createTask(@RequestBody TaskRequest taskRequest){
        TaskEntity task = new TaskEntity(taskRequest);
        return ResponseEntity.ok(this.taskRepository.save(task));
    }
}
