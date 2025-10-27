package com.microservice.service.tasks;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Task")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "task")
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String email;

    private LocalDateTime dueDate;

    private Boolean notified;

    public TaskEntity(TaskRequest task) {
        this.title = task.title();
        this.email = task.email();
        this.dueDate = task.dueDate();
        this.notified = task.notified();
    }
}
