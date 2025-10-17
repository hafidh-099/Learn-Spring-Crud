package com.haf_dev.CRUD.demo.Repository;

import com.haf_dev.CRUD.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

   Optional<User> findByEmail(String email);
}
