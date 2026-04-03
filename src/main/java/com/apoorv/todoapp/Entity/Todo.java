package com.apoorv.todoapp.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private  String taskContent;
    private boolean taskStatus;


    public boolean getTaskStatus() {
        return taskStatus;
    }
}
