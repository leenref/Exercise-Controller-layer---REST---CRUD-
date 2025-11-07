package com.example.tasktrackercrud.Controller;

import com.example.tasktrackercrud.ApiResponse.ApiResponse;
import com.example.tasktrackercrud.Model.Task;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();


    @GetMapping("/get")
    public ArrayList<Task> getTask() {
        return tasks;
    }


    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }


    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable String id, @RequestBody Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                tasks.set(i, task);
                return new ApiResponse("Task updated successfully");
            }
        }
        return new ApiResponse("Task not found");
    }


    
    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable String id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                tasks.remove(i);
                return new ApiResponse("Task deleted successfully");
            }
        }
        return new ApiResponse("Task not found");
    }


    @PutMapping("/updateStatus/{id}")
    public ApiResponse changeStatus(@PathVariable String id, @RequestBody boolean status) {
        for (Task t : tasks) {
            if (t.getId().equals(id)) {
                t.setStatus(status);
                return new ApiResponse("Task status updated successfully");
            }
        }
        return new ApiResponse("Task not found");
    }




    @GetMapping("/search/{title}")
    public ApiResponse search(@PathVariable String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                return new ApiResponse("Task found: " + t.toString());
            }
        }
        return new ApiResponse("Task not found");
    }
}
