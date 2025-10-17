package com.haf_dev.CRUD.demo.Entity;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

import java.util.function.UnaryOperator;

@Entity
@Table(name = "users",schema = "users_schema", uniqueConstraints = {
        @UniqueConstraint(name = "email_contraint",columnNames = "email" )
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false,name = "First Name",length = 100)
    private String firstName;
    @Column(nullable = false ,name = "Last Name",length = 100)
    private String lastName;
    @Column(nullable = false,name = "Email",length = 100)
    private String email;

    public User() {
    }

    public User(long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
