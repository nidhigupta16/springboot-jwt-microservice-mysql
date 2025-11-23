package com.example.auth.controller;

import com.example.auth.dto.SignUpRequest;
import com.example.auth.entity.User;
import com.example.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<User> createUser(@RequestBody SignUpRequest request) {
        User created = userService.createUser(request);
        return ResponseEntity.ok(created);
    }
}
