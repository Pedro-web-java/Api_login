package com.example.google.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController

public class MainController {
    @RequestMapping("/")
    public String home(){
        return "Hello World";
    }
    public Principal user(Principal user){
        return user;
    }

}
