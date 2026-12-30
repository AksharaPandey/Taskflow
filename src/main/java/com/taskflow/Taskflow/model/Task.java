package com.taskflow.Taskflow.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Task {
   private int id;
   private String title;
   private String description;
   private TaskStatus status;
}
