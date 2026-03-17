package com.scoring.scoring_service.service.impl;

import com.scoring.scoring_service.dao.UserDao;
import com.scoring.scoring_service.dto.UserDto;
import com.scoring.scoring_service.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    @Override
    public String addUser(UserDto userDto) {
        return userDao.addUser(userDto);
    }

    @Override
    public UserDto getUserByUnc(String unc) {
        return userDao.getUserByUnc(unc);
    }
}
