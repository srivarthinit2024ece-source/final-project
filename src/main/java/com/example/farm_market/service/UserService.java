package com.example.farm_market.service;

import com.example.farm_market.model.dto.UserDto;
import java.util.List;

public interface UserService {
    List<UserDto> getUsers();
    void createUser(UserDto userDto);
    void deleteUser(Integer userId);

}
