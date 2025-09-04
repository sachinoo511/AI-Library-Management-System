package com.pineaster.lms.controller;

import com.pineaster.lms.entity.User;
import com.pineaster.lms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user){
        User createUser = userService.createUser(user);

        return new ResponseEntity<>(createUser, HttpStatus.CREATED);
    }


    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Integer userId){
        Optional<User> user = userService.getUserById(userId);
        return  user.map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));




    }

    @PutMapping("/{userId}")
    public  ResponseEntity<User> updateUser(@PathVariable Integer userId, @RequestBody User updateUser){

        User user = userService.updateUser(userId,updateUser);
        if(user!=null){
            return new ResponseEntity<>(user,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }


    @DeleteMapping("/{userId}")
    public  ResponseEntity<Void> deleteUserById(@PathVariable Integer userId){
        userService.deleteUser(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
