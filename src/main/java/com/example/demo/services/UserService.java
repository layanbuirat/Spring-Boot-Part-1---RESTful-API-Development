package com.example.demo.services;

import org.springframework.stereotype.Service;
import com.example.demo.models.User;
import java.util.ArrayList;
import java.util.Arrays;

@Service
public class UserService {
    private ArrayList<User> userList = new ArrayList<User>(Arrays.asList(
            new User("Tarek", "tarek123", "Tarek@gmail.com"),
            new User("Saleh", "saleh111", "s@hotmail.com")
    ));

    // GET ALL
    public ArrayList<User> getUserList() {
        return this.userList;
    }

    // ADD
    public boolean addUserToUserList(User user) {
        return userList.add(user);
    }

    // DELETE
    public boolean deleteUserByUserName(String userName) {
        return userList.removeIf(user -> user.getUserName().equals(userName));
    }

    // UPDATE
    public boolean updateUser(String userName, User updatedUser) {
        for (User user : userList) {
            if (user.getUserName().equals(userName)) {
                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                return true;
            }
        }
        return false;
    }
}