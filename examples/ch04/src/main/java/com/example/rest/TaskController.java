package com.example.rest;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projects/{projectId}/tasks") // 상위 리소스 ID가 경로에 들어감
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping // GET /projects/{projectId}/tasks
    public List<TaskDto> list(@PathVariable Long projectId) {
        return taskService.findByProjectId(projectId);
    }

    @GetMapping("/{taskId}") // GET /projects/{projectId}/tasks/{taskId}
    public TaskDto detail(@PathVariable Long projectId, @PathVariable Long taskId) {
        return taskService.findByIdWithinProject(projectId, taskId);
    }

    @ResponseStatus(HttpStatus.CREATED) // 201 Created
    @PostMapping // POST /projects/{projectId}/tasks
    public TaskDto create(@PathVariable Long projectId, @RequestBody TaskCreateDto dto) {
        return taskService.createTask(projectId, dto);
    }
}
