package com.example.smarthome.security;

import com.example.smarthome.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import com.example.smarthome.entity.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {
private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username){
     User user=userRepository.findUserByUsername(username)
             .orElseThrow(()-> new UsernameNotFoundException("User not found"));

     return new SecurityUserDetails(user);
    }
}
