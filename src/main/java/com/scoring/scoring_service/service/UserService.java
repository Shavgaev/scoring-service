package com.scoring.scoring_service.service;

import com.scoring.scoring_service.dto.UserDto;

public interface UserService {
    String addUser(UserDto userDto);
    UserDto getUserByUnc(String unc);
}
