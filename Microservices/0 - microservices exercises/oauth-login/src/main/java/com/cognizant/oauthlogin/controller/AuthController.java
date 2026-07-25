package com.cognizant.oauthlogin.controller;

import com.cognizant.oauthlogin.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username) {

        String token = jwtTokenProvider.createToken(username);

        return Map.of("token", token);
    }
}