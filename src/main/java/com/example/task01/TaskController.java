package com.example.task01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//DTO
record TaskItemDto(int id, String title, boolean done){}

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final List<TaskItemDto> tasks= List.of(
            new TaskItemDto(1, "Set up Spring Boot Project", true),
            new TaskItemDto(2, "Finish Task 01 controller", false)
    );

    @GetMapping
    public List<TaskItemDto> allTasks(){
        return tasks;
    }

    @GetMapping("/{id}")
    public TaskItemDto oneTask(@PathVariable int id){
        return tasks.stream()
                .filter(t->t.id()==id)
                .findFirst()
                .orElseThrow(()-> new IllegalArgumentException("Task not found: "+id));
    }
}
