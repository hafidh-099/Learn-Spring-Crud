package com.haf_dev.CRUD.demo.Mapper;

import com.haf_dev.CRUD.demo.DTO.UserDTO;
import com.haf_dev.CRUD.demo.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MapstractClass {
    //we must provide implementation to this class
    MapstractClass mapper = Mappers.getMapper(MapstractClass.class);
    //convert user to dto
    UserDTO convetToDto(User user);
    //convert dto to user
    User convertToEntity(UserDTO userDTO);
}
