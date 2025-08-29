package com.example.demo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.example.demo.repository.MessageService;
@Service
@Primary
public class SMSService implements MessageService{

    public String getMessage(){
        return "SMS Sent!";
    }
    public String serviceName(){
        return "sms";
    }
}
