package com.example.demo.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.example.demo.repository.MessageService;
@Service
@Qualifier("emailService")
public class EmailService implements MessageService{

    public String getMessage(){
        return "Email Sent!";
    }
    public String serviceName(){
        return "email";
    }
}
