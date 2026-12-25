package com.project.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.mapper.UserMapper;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Transactional
    public int saveUser(String userId, String userName,
                        String userPhone, String userEmail) {
        Map<String, Object> param = new HashMap<String, Object>();
        param.put("userId", userId);
        param.put("userName", userName);
        param.put("userPhone", userPhone);
        param.put("userEmail", userEmail);
        return userMapper.insertUser(param);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getUser(String userId) {
        return userMapper.selectUser(userId);
    }

    @Transactional
    public int updateUser(String userId, String userName,
                          String userPhone, String userEmail) {
        Map<String, Object> param = new HashMap<String, Object>();
        param.put("userId", userId);
        param.put("userName", userName);
        param.put("userPhone", userPhone);
        param.put("userEmail", userEmail);
        return userMapper.updateUser(param);
    }
}
