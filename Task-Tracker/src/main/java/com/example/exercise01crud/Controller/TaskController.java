package com.example.exercise01crud.Controller;

import com.example.exercise01crud.Api.ApiResponse;
import com.example.exercise01crud.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    //Create new ArrayList.
    ArrayList<Task> tasks = new ArrayList<>();

    //point 1: Return tasks array.
    @GetMapping("/get-task")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    //point 2: Add new object to tasks array.
    @PostMapping("/add-task")
    public ApiResponse addTasks(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    //point 3: Update exist task, we can access by index of task in array
    @PutMapping("/update-task/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        if (index < 0 || index >= tasks.size()) {
            return new ApiResponse("Task not found");
        } else {
            tasks.set(index, task);
            return new ApiResponse("Task updated successfully");
        }

    }

    //point 4: Delete exist Task by index.
    @DeleteMapping("/delete-task/{index}")
    public ApiResponse deleteTask(@PathVariable int index) {
        if (index < 0 || index >= tasks.size()) {
            return new ApiResponse("Task not found");
        } else {
            tasks.remove(index);
            return new ApiResponse("Task deleted successfully");
        }
    }

    //point 5: Change Task Status as done or not done.
    @PutMapping("/update-status/{index}")
    public ApiResponse updateStatus(@PathVariable int index) {
        if (index < 0 || index >= tasks.size()) {
            return new ApiResponse("Task not found");
        } else {
            Task task = tasks.get(index);
            task.setStatus(!task.isStatus());
            return new ApiResponse("Task status changed successfully");
        }
    }

    //point 6: Search for task by title.
    @GetMapping("/search-title/{title}")
    public Task searchTask(@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;
    }
}
