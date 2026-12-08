package com.example.himehinaapi.security;

import com.example.himehinaapi.dto.User;
import com.example.himehinaapi.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String user_name) throws UsernameNotFoundException {
        User user = userRepository.selectUserByUser_name(user_name);

        if (user == null) {
            throw new UsernameNotFoundException(user_name);
        }

        return new CustomUserDetails(user);
    }

}
