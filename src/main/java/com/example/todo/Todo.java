package com.example.todo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Todo {

    @Id // 고유 번호 필드
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 번호 자동생성
    private Long id; // 고유 번호
    private String task; // 할 일

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private boolean completed; // 완료 여부 (true: 완료, false: 미완료)

}
