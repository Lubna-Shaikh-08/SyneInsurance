package com.insurance.user.controller;

import com.insurance.user.dto.AuthRequest;
import com.insurance.user.entity.User;
import com.insurance.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String addNewUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    @GetMapping("/validate")
    public String validateUser(Authentication authentication) {
        // If execution reaches here, Basic Auth passed key
        // Return the authorities (Roles) of the authenticated user
        return authentication.getAuthorities().toString();
    }
}
