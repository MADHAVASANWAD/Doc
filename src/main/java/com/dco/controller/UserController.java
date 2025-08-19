package com.dco.controller;

import com.dco.entity.User;
import com.dco.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createAccount")
    public String createAccount(@ModelAttribute("createUser") User user){
        return userService.createUser(user);
    }
}
