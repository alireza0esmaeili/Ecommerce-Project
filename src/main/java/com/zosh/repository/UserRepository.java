package com.zosh.repository;

import com.zosh.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


    User findByEmail(String email);

    boolean existsUserByEmail(String email);
}
