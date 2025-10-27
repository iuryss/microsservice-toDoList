package com.microservice.service.tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskNotificationScheduling {

    private final TaskService taskService;

    public TaskNotificationScheduling(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 60)
    public void checkAndNotifyTasks(){
        this.taskService.SendNotificationForDueTasks();
    }
}
