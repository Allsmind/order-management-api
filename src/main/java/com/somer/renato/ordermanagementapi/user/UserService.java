package com.somer.renato.ordermanagementapi.user;

import com.somer.renato.ordermanagementapi.user.dto.UserCreate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUser(UserCreate userCreate) {
        String encodedPassword = passwordEncoder.encode(userCreate.rawPassword());

        User user = new User(userCreate.name(), userCreate.email(), encodedPassword, Role.USER);
        return userRepository.save(user);
    }


}
