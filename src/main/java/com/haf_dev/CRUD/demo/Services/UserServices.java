package com.haf_dev.CRUD.demo.Services;

import com.haf_dev.CRUD.demo.DTO.UserDTO;
import com.haf_dev.CRUD.demo.Entity.User;

import java.util.List;

public interface UserServices {
    //create user
    UserDTO createUser(UserDTO user);
    //get user by id
    UserDTO getById(Long userId);
    //get all user
    List<UserDTO> getAllUser();
    //update
    UserDTO updateUser(UserDTO userDTO);
    //delete
    void deleteUser(Long userId);
}
