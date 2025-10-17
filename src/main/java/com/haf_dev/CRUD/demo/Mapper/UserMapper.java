package com.haf_dev.CRUD.demo.Mapper;

import com.haf_dev.CRUD.demo.DTO.UserDTO;
import com.haf_dev.CRUD.demo.Entity.User;

//we put common logic which is convert entity to dto and vice versa
//we use static method to make this method available without create instance
public class UserMapper {

    // convert user entity to user dto
    public static UserDTO mapTouserDTO(User user){
        UserDTO userDTO = new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
        //now this class will map user entity to userDTO
        return userDTO;
    }

    //convert user DTO to user Entity
    public static User mapToUserEntity(UserDTO userDTO){
        User user = new User(
                userDTO.getId(),
                userDTO.getFirstName(),
                userDTO.getLastName(),
                userDTO.getEmail()
        );
        return user;
    }

}
