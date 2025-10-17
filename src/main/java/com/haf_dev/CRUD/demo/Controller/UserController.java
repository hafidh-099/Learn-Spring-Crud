package com.haf_dev.CRUD.demo.Controller;

import com.haf_dev.CRUD.demo.DTO.UserDTO;
import com.haf_dev.CRUD.demo.Entity.User;
import com.haf_dev.CRUD.demo.Exception.CustomError;
import com.haf_dev.CRUD.demo.Exception.UserNotFoundException;
import com.haf_dev.CRUD.demo.Services.UserServices;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//we use tag to provide api info to swagger
@Tag(
        name = "CRUD rest api for user resource",
        description = "Create,Update,Get,Delete User api"
)
@RestController
@RequestMapping("api/v1/user")
public class UserController {

    @Autowired
    private UserServices userServices;

    //dependency injection
    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    //this to provide info to specific api to swagger
    @Operation(
            summary = "Create user api",
            description = "This is used to create and save user to Db"
    )
    //this is used to provide response info to swagger for this api
    @ApiResponse(
            responseCode = "201",
            description = "Htt status 201 created"
    )

    @PostMapping("add")
    ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO user){
       UserDTO saveduser =  userServices.createUser(user);
       return new ResponseEntity<>(saveduser,HttpStatus.CREATED);

    }

    //this to provide info to specific api to swagger
    @Operation(
            summary = "Get specific user api",
            description = "This is used to fetch specific user from Db"
    )
    //this is used to provide response info to swagger for this api
    @ApiResponse(
            responseCode = "200",
            description = "Htt status 200 Ok"
    )
    @GetMapping("{id}")
    ResponseEntity<UserDTO> getById(@PathVariable("id") long myid){
       UserDTO user = userServices.getById(myid);
       return ResponseEntity.ok(user);
    }

    //this to provide info to specific api to swagger
    @Operation(
            summary = "Get all user",
            description = "This is used to fetch all users from Db"
    )
    //this is used to provide response info to swagger for this api
    @ApiResponse(
            responseCode = "200",
            description = "Htt status 200 ok"
    )
    @GetMapping
    ResponseEntity<List<UserDTO>> getAll(){
        List<UserDTO> users = userServices.getAllUser();
        return ResponseEntity.ok(users);
    }

    //this to provide info to specific api to swagger
    @Operation(
            summary = "Update user api",
            description = "This is used to update existing user and save  to Db"
    )
    //this is used to provide response info to swagger for this api
    @ApiResponse(
            responseCode = "200",
            description = "Htt status 200 ok"
    )
    @PutMapping("/update/{id}")
    //updateuser
    public ResponseEntity<UserDTO> updateUser(@Valid @RequestBody UserDTO userDTO,@PathVariable("id") Long userId){
        userDTO.setId(userId);
        UserDTO updateduser = userServices.updateUser(userDTO);
        return new ResponseEntity<>(updateduser,HttpStatus.OK);
    }

    //this to provide info to specific api to swagger
    @Operation(
            summary = "Delete user api",
            description = "This is used to delete existing user from Db"
    )
    //this is used to provide response info to swagger for this api
    @ApiResponse(
            responseCode = "200",
            description = "Htt status 200 ok"
    )

    @DeleteMapping("delete/{id}")
    //delete user
    public ResponseEntity<String> deleteUser(@PathVariable("id") Long userId){
        userServices.deleteUser(userId);
        return ResponseEntity.ok("User success deleted");
    }
//    @ExceptionHandler(UserNotFoundException.class)
//    //error handling
//    public ResponseEntity<CustomError> handleCustomError(UserNotFoundException userNotFoundException, WebRequest webRequest){
//        //create instance of your custom error class
//        CustomError customError = new CustomError(
//                LocalDateTime.now(),
//                userNotFoundException.getMessage(),
//                webRequest.getDescription(false),
//                "user not found"
//        );
//        return new ResponseEntity<>(customError,HttpStatus.NOT_FOUND);
//    }

}
