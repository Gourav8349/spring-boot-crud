package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.example.demo.repository.MessageService;

@Service
public class NotificationService {
@Autowired
@Qualifier("emailService")
  public MessageService messageService;

  public String notifyUser(){
    return messageService.serviceName();
  }
}
