package com.taskflow.Taskflow.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TaskController {
    @GetMapping("/hello")
   public String hello() {
       return "Hello Taskflow!";
   }
   @GetMapping("/tasks")
   public String tasks(){
    return "Welcome to taskflow's task management system!";
   }
  
}
