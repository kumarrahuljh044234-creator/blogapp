package com.blogapp.blogapp.services;

import com.blogapp.blogapp.payload.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto updateUser(UserDto userDto, int userId);

    UserDto getUserById(int userId);

    List<UserDto> getAllUsers();

    void deleteUser(int userId);
}
