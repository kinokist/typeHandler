package com.project.mapper;

import java.util.Map;

public interface UserMapper {
    int insertUser(Map<String, Object> param);
    Map<String, Object> selectUser(String userId);
    int updateUser(Map<String, Object> param);
}
