package com.example.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class TodoController {
    
    @Autowired
    private TodoRepository todoRepository; //TodoRepository를 사용하기 위해 주입

    // 할 일 추가
    @PostMapping("/api/todos")
    public Todo addTodo(@RequestParam String task) {
        Todo todo = new Todo();
        todo.setTask(task);
        todo.setCompleted(false);
        todoRepository.save(todo);
        return todo;
    }

    // 전체 리스트 조회
    @GetMapping("/api/todos")
    public List<Todo> getTodos() {
        return todoRepository.findAll();
    }

    // 처리 상태 토글변경
    @PutMapping("/api/todos/{id}/toggle")
    public List<Todo> toggleTodo() {
        return todoRepository.findAll();
    }
}


