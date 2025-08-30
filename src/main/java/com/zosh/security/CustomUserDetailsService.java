package com.zosh.security;

import com.zosh.entity.Seller;
import com.zosh.entity.User;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.SellerRepository;
import com.zosh.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(username);
        if (user != null){
            return AuthUser.builder()
                    .id(user.getId())
                    .email(user.getEmail())
                    .password(user.getPassword())
                    .role(user.getRole().name())
                    .build();
        }

        Seller seller = sellerRepository.findByEmail(username);
        if (seller != null){
            return AuthUser.builder()
                    .id(seller.getId())
                    .email(seller.getEmail())
                    .password(seller.getPassword())
                    .role(seller.getRole().name())
                    .build();
        }

        throw new NotFoundException("user / seller not found");

    }


}
