package com.example.farm_market.service.impl;

import com.example.farm_market.model.dto.UserDto;
import com.example.farm_market.model.entity.UserEntity;
import com.example.farm_market.repository.UserRepository;
import com.example.farm_market.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
@Autowired
private UserRepository userRepository;
    @Override
    public List<UserDto> getUsers() {
        List<UserDto> userDtos = new ArrayList<>();
       List<UserEntity> userEntities = userRepository.findAll();
       for (UserEntity userEntity : userEntities) {
           UserDto userDto = new UserDto();
           userDto.setName(userEntity.getName());
           userDto.setUsername(userEntity.getUsername());
           userDto.setPassword(userEntity.getPassword());
           userDtos.add(userDto);
       }
          return  userDtos;
    }

    @Override
    public void createUser(UserDto userDto) {
           UserEntity userEntity = new UserEntity();
           userEntity.setName(userDto.getName());
           userEntity.setUsername(userDto.getUsername());
           userEntity.setPassword(userDto.getPassword());
           userEntity.setRole(userDto.getRole());
           userRepository.save(userEntity);
    }

    @Override
    public void deleteUser(Integer userId) {
     if (userRepository.existsById(userId)) {
         userRepository.deleteById(userId);
     }
     else{
         throw new RuntimeException("User not found");
     }

    }
}
