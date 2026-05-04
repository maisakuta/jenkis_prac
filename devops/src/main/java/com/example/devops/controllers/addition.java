package com.example.devops.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class addition {

    @RequestMapping("/hello")
    public String greeting(){
        return "hello";
    }

}
