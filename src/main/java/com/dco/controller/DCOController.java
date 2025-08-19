package com.dco.controller;

import com.dco.entity.User;
import com.dco.entity.UserProfile;
import com.dco.service.UserProfileService;
import com.dco.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DCOController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserProfileService userProfileService;

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/userprofile/{id}")
    public UserProfile getUserprofile(@PathVariable int id) {
        return userService.getUserProfile(id);
    }

}
