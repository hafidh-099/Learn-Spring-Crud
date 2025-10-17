package com.haf_dev.CRUD.demo.Services.Implementation;

import com.haf_dev.CRUD.demo.DTO.UserDTO;
import com.haf_dev.CRUD.demo.Entity.User;
import com.haf_dev.CRUD.demo.Exception.EmailAlreadyExist;
import com.haf_dev.CRUD.demo.Exception.UserNotFoundException;
import com.haf_dev.CRUD.demo.Mapper.MapstractClass;
import com.haf_dev.CRUD.demo.Mapper.UserMapper;
import com.haf_dev.CRUD.demo.Repository.UserRepository;
import com.haf_dev.CRUD.demo.Services.UserServices;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class UserServicesImp implements UserServices {

    @Autowired
   private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepository;

    public UserServicesImp(ModelMapper modelMapper, UserRepository userRepository) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO createUser(UserDTO userdto) {

       Optional<User> optionalUser = userRepository.findByEmail(userdto.getEmail());
       if(optionalUser.isPresent()){
           throw new EmailAlreadyExist("address "+userdto.getEmail());
       }
        //convert userDTO to user entity
        //User user1 = new User(userdto.getId(),userdto.getFirstName(),userdto.getLastName(),userdto.getEmail());
        //********use maper class
       // User user1 = UserMapper.mapToUserEntity(userdto);

//*********use modelmapper(take source and destination)

//        User user1 = modelMapper.map(userdto,User.class);
        //using mapstract
        User user1 = MapstractClass.mapper.convertToEntity(userdto);

        User saveduser = userRepository.save(user1);
        //convert user to userDTO in order to return as response
//        UserDTO saveduserDTO = new UserDTO(
//                saveduser.getId(),
//                saveduser.getFirstName(),
//                saveduser.getLastName(),
//                saveduser.getEmail()
//        );
        //convert this to
//        UserDTO saveduserDTO = UserMapper.mapTouserDTO(user1);
//        UserDTO saveduserDTO = modelMapper.map(saveduser,UserDTO.class);
        //using mapstract class
        UserDTO saveduserDTO = MapstractClass.mapper.convetToDto(user1);
        return saveduserDTO;
    }



    @Override
    public UserDTO getById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                ()->new UserNotFoundException("User","id",userId)
        );
//        UserDTO userDTO = UserMapper.mapTouserDTO(user);
//        UserDTO userDTO =modelMapper.map(user,UserDTO.class);
        //using mapstract
        UserDTO userDTO =MapstractClass.mapper.convetToDto(user);
        return userDTO;
    }

    @Override
    public List<UserDTO> getAllUser() {
        List<User> users =  userRepository.findAll();
//        return users.stream()
//                .map(UserMapper::mapTouserDTO)
//                .collect(Collectors.toList());
//        return users.stream()
//                .map((user -> modelMapper.map(user,UserDTO.class)))
//                .collect(Collectors.toList());
        return users.stream()
                .map((user -> MapstractClass.mapper.convetToDto(user)))
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO) {
           User existingUser = userRepository.findById(userDTO.getId()).orElseThrow(
                   ()->new UserNotFoundException("User","id",userDTO.getId())
           );
           existingUser.setFirstName(userDTO.getFirstName());
           existingUser.setLastName(userDTO.getLastName());
           existingUser.setEmail(userDTO.getEmail());
           User updateduser = userRepository.save(existingUser);
//           return UserMapper.mapTouserDTO(updateduser);
//        return modelMapper.map(updateduser,UserDTO.class);
        //using mapstract class
        return MapstractClass.mapper.convetToDto(updateduser);
    }

    @Override
    public void deleteUser(Long userId) {
        User user1 = userRepository.findById(userId).orElseThrow(
                ()->new UserNotFoundException("User","id",userId)
        );
        userRepository.delete(user1);
    }
}
