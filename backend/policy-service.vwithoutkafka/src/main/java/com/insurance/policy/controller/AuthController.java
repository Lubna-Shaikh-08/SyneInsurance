package com.insurance.policy.controller;

import com.insurance.policy.config.JwtService;
import com.insurance.policy.dto.AuthRequest;
import com.insurance.policy.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/*
 * @RestController
 * 
 * @RequestMapping("/auth")
 * public class AuthController {
 * 
 * @Autowired
 * private JwtService service;
 * 
 * @Autowired
 * private AuthenticationManager authenticationManager;
 * 
 * @PostMapping("/token")
 * public AuthResponse getToken(@RequestBody AuthRequest authRequest) {
 * Authentication authenticate = authenticationManager.authenticate(
 * new UsernamePasswordAuthenticationToken(authRequest.getUsername(),
 * authRequest.getPassword()));
 * if (authenticate.isAuthenticated()) {
 * return new AuthResponse(service.generateToken(authRequest.getUsername()));
 * } else {
 * throw new RuntimeException("Invalid access");
 * }
 * }
 * 
 * @GetMapping("/validate")
 * public String validateToken(@RequestParam("token") String token) {
 * service.validateToken(token, service.extractUsername(token));
 * return "Token is valid";
 * }
 * }
 */
