package com.example.weblab2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    private int priority;
    private boolean done;

    public Long getId() {return id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public int getPriority() {return priority;}
    public void setPriority(int priority) {this.priority = priority;}

    public boolean isDone() {return done;}
    public void setDone(boolean done) {this.done = done;}
}