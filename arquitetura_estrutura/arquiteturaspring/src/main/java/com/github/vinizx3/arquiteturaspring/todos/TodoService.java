package com.github.vinizx3.arquiteturaspring.todos;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

    private TodoRepository repository;
    private TodoValidator validator;
    private MailSender sender;

    public TodoService(TodoRepository repository, TodoValidator validator, MailSender sender){
        this.repository = repository;
        this.validator = validator;
        this.sender = sender;
    }

    public TodoEntity save(TodoEntity todo){
        validator.validate(todo);
        return repository.save(todo);
    }

    public void updateStatus(TodoEntity todo){
        repository.save(todo);
        String status = todo.getDone() == Boolean.TRUE ? "done" : "not done";
        sender.send("Todo: " + todo.getDescription() + " has been updated to " + status);
    }

    public TodoEntity searchById(Integer id){
        return repository.findById(id).orElse(null);
    }
}
