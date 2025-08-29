package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.service.NotificationService;

@Controller
@RequestMapping("/abc")
public class HelloController {

    @Autowired
    private NotificationService notificationService; // best practice: private

    @GetMapping("/message")
    public String printMessage() {
        String msgName = notificationService.notifyUser();

        if ("email".equals(msgName)) {
            return "emailMessage";  // This loads emailMessage.html from templates
        } else {
            return "smsMessage";    // This loads smsMessage.html
        }
    }
}
