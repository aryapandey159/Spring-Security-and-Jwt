package com.security.SecurityEx.Controller;

import com.security.SecurityEx.Entity.User;
import com.security.SecurityEx.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class userController {

    @Autowired
    UserService userService;
    @PostMapping("/register")
    public User register(@RequestBody User user){
         userService.register(user);
         return user;
    }

    @PostMapping("/userlogin")
    public String login(@RequestBody User user){
        return userService.verify(user);
    }
}
