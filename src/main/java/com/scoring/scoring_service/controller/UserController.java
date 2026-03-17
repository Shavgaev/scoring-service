package com.scoring.scoring_service.controller;

import com.scoring.scoring_service.dto.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserDto userDto) {
        return ResponseEntity.ok("success added user with ucn: " + userDto.getUnc());
    }
}
