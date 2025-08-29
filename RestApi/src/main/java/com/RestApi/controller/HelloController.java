package com.RestApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {

      @GetMapping("/home")
        public String homePage(){
            return "Welcome to Home Page";
       }
      @GetMapping("/register")
         public String registerPage(){
            return "Register here";
         }  
       @GetMapping("/login")
        public String loginPage(){
            return "Login here";
        }  
        @GetMapping("/logout")
        public String logoutPage(){
            return "Logout here";
        }
        @GetMapping("/enroll")
        public String buyCourse(){
            return "Successfully Enrolled Java";
        }
}
