package com.scoring.scoring_service.controller;

import com.scoring.scoring_service.dto.UserDto;
import com.scoring.scoring_service.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserDto userDto) {
        String response = userService.addUser(userDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{unc}")
    public ResponseEntity<UserDto> getUserByUnc(@PathVariable String unc) {
        return ResponseEntity.ok(userService.getUserByUnc(unc));
    }

}
