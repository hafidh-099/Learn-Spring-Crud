package com.haf_dev.CRUD.demo.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

//provide schema information to the swagger
@Schema(
        description = "This is user Data transfer objects"
)


//don't include sensitive information in dto class .this class will send only needed information to user
//we put entity field from our entity class (but only needed field not all)
public class UserDTO {

    private long id;
    //provide schema info to the swigger api
    @Schema(
            description = "This field is used to describe user first name"
    )
    //not empty and null & return custom message
    @NotEmpty(message = "Jina la kwanza haliwezi kua tupu")
    private String firstName;
    @Schema(
            description = "This field is used to describe user last name"
    )
    @NotEmpty(message = "Jina la mwisho haliwezi kua tupu")
    private String lastName;
    @NotEmpty(message = "email haliwezi kua tupu")
    //for check valid email address
    @Email(message = "email yako haipo sawa")
    private String email;

    public UserDTO() {
    }

    public UserDTO(long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
