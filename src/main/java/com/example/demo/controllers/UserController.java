package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.models.User;
import com.example.demo.services.UserService;
import java.util.ArrayList;

@RestController
public class UserController {

    @Autowired
    UserService service;

    // GET ALL USERS
    @RequestMapping("/users")
    public ArrayList<User> getAllUsers() {
        return service.getUserList();
    }

    // ADD USER
    @RequestMapping(method = RequestMethod.POST, value = "/users")
    public boolean addUser(@RequestBody User user) {
        return service.addUserToUserList(user);
    }

    // DELETE USER
    @RequestMapping(method = RequestMethod.DELETE, value = "/users/{userName}")
    public boolean deleteUser(@PathVariable String userName) {
        return service.deleteUserByUserName(userName);
    }

    // UPDATE USER
    @RequestMapping(method = RequestMethod.PUT, value = "/users/{userName}")
    public boolean updateUser(@RequestBody User user, @PathVariable String userName) {
        return service.updateUser(userName, user);
    }
}