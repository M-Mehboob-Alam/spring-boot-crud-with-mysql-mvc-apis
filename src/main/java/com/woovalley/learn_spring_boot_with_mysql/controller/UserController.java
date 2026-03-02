package com.woovalley.learn_spring_boot_with_mysql.controller;


import com.woovalley.learn_spring_boot_with_mysql.entity.User;
import com.woovalley.learn_spring_boot_with_mysql.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User savedUser = userService.createUser(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("{userId}")
    public ResponseEntity<User> getUser(@PathVariable Long userId){
      User user = userService.getUserById(userId);
      return  new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
       List<User> userList = userService.getAllUsers();
       return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @PutMapping("{userId}")
    public  ResponseEntity<User> updateUser(@PathVariable Long userId, @RequestBody User user){
        user.setId(userId);
       User  updatedUser = userService.updateUser(user);
       return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("{userId}")
    public ResponseEntity<String>  deleteUser(@PathVariable Long userId){
        userService.deleteUser(userId);
        return new ResponseEntity<>("deleted user",HttpStatus.OK);
    }

}
