package com.example.rest;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

// 연습용 서비스: DB 대신 메모리의 List에 저장합니다.
@Service
public class TaskService {
    private final List<TaskDto> store = new ArrayList<>();
    private long sequence = 0;

    public List<TaskDto> findByProjectId(Long projectId) {
        return store.stream().filter(t -> t.getProjectId().equals(projectId)).toList();
    }

    public TaskDto findByIdWithinProject(Long projectId, Long taskId) {
        return store.stream()
                .filter(t -> t.getProjectId().equals(projectId) && t.getId().equals(taskId))
                .findFirst().orElse(null);
    }

    public TaskDto createTask(Long projectId, TaskCreateDto dto) {
        TaskDto task = new TaskDto(++sequence, projectId, dto.getTitle());
        store.add(task);
        return task;
    }
}
