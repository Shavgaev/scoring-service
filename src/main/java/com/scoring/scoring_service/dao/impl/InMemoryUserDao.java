//package com.scoring.scoring_service.dao.impl;
//
//import com.scoring.scoring_service.dao.UserDao;
//import com.scoring.scoring_service.dto.UserDto;
//import org.springframework.stereotype.Repository;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Repository
//public class InMemoryUserDao implements UserDao {
//    private final Map<String, UserDto> users;
//
//    public InMemoryUserDao() {
//        users = new HashMap<>();
//    }
//
//    @Override
//    public String addUser(UserDto userDto) {
//        users.put(userDto.getUnc(),userDto);
//        return "success added user with ucn: " + userDto.getUnc();
//    }
//
//    @Override
//    public UserDto getUserByUnc(String unc) {
//        return users.get(unc);
//    }
//}
