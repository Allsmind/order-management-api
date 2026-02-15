package com.somer.renato.ordermanagementapi.user;

import com.somer.renato.ordermanagementapi.user.dto.UserCreate;
import com.somer.renato.ordermanagementapi.user.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(
            @RequestBody UserCreate request
    ) {
        User user = userService.createUser(request);

        UserResponse response = new UserResponse(
                user.getName(),
                user.getEmail(),
                user.getRole().toString()
        );
        return ResponseEntity.ok(response);
    }



}
