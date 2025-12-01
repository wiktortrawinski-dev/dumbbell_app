package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.Collections;

@Service
public class UserDetailsServiceImplem implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImplem(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // znajdź użytkownika w bazie danych
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Użytkownik nie został znaleziony: " + username));

        // mapowanie Twojego obiektu User na UserDetails Springa

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPasswordHash(),
                Collections.singletonList(new SimpleGrantedAuthority("USER"))
        );
    }
}