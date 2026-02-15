package com.somer.renato.ordermanagementapi.auth;

import com.somer.renato.ordermanagementapi.auth.dto.LoginRequest;
import com.somer.renato.ordermanagementapi.auth.dto.LoginResponse;
import com.somer.renato.ordermanagementapi.user.User;
import com.somer.renato.ordermanagementapi.user.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService, UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );
        User user = userRepository.findUserByEmail(request.email()).orElseThrow();
        String token = jwtService.generateToken(user);

        return new LoginResponse(token, 3600L);
    }
}
