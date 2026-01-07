package com.security.SecurityEx.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greet {

    @GetMapping("/")
    public String hello(HttpServletRequest request){
       return "Welcome to spring security"+" "+ request.getSession().getId();
    }
}
