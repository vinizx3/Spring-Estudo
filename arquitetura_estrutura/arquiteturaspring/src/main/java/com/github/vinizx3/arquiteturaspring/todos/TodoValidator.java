package com.github.vinizx3.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

import javax.xml.validation.Validator;

@Component
public class TodoValidator {

    private TodoRepository todoRepository;

    public TodoValidator(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public void validate(TodoEntity todo){
        boolean exists = todoRepository.existsByDescription(todo.getDescription(), todo.getId());
        if (exists) {
            throw new IllegalArgumentException("already exists");
        }
    }

    private boolean existTodoDescription(String description, Integer id){
        return todoRepository.existsByDescription(description, id);
    }

}
