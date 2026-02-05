package com.github.vinizx3.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {

    public void send(String message){
        System.out.println("sending email: " + message);
    }
}
