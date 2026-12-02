package com.cloud.deployment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {


    @GetMapping
    public String defaultMessage(){
        return "default msg";
    }


    @GetMapping("/hello")
    public String welcome(){
        return "welcome to springboot";
    }



}


// MVC

/*

M : MODEL
V : VIEW ( html )
C : CONTROLLER


GET http://localhost:8080/hello

 welcome to springboot

 */