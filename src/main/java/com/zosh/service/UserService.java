package com.zosh.service;

import com.zosh.entity.User;

public interface UserService {

    User findUserByJwt(String jwt);

    User findUserByEmail(String email);

}
