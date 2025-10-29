package com.example.farm_market.controller;

import com.example.farm_market.model.dto.UserDto;
import com.example.farm_market.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserDto> getUsers() {
        return userService.getUsers();
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserDto userDto) {
        userService.createUser(userDto);
        return ResponseEntity.ok().body("User created");
    }
    @DeleteMapping("/{userid}")
    public ResponseEntity<String> deleteUser(@PathVariable ("userId") Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok().body("User account is deleted succesfully");
    }

}
