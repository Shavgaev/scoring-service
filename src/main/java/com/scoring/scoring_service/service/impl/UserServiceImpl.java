package com.scoring.scoring_service.service.impl;

import com.scoring.scoring_service.dto.UserDto;
import com.scoring.scoring_service.service.UserService;
import com.scoring.scoring_service.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.scoring.scoring_service.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public String addUser(UserDto userDto) {
        User user = User.builder()
                .unc(userDto.getUnc())
                .name(userDto.getName())
                .phone(userDto.getPhone())
                .email(userDto.getEmail())
                .build();
        userRepository.save(user);
        return "succes added user with ucn: " + userDto.getUnc();
    }

    @Override
    public UserDto getUserByUnc(String unc) {
        User user = userRepository.findById(unc)
                .orElseThrow(() -> new RuntimeException("User not found with unc: " + unc));
        return UserDto.builder()
                .unc(user.getUnc())
                .name(user.getName())
                .phone(user.getPhone())
                .email(user.getEmail())
                .build();
    }
}
