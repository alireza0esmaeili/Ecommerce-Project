package com.zosh.service.impl;

import com.zosh.entity.User;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.UserRepository;
import com.zosh.security.JwtUtils;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserRepository userRepository;


    @Override
    public User findUserByJwt(String jwt) {

        String email = jwtUtils.extractUsername(jwt.substring(7));
        User user = findUserByEmail(email);
        return user;
    }

    @Override
    public User findUserByEmail(String email) {

        User user = userRepository.findByEmail(email);
        if (user == null ) throw new NotFoundException("user not found with email : " + email);
        return user;
    }
}
