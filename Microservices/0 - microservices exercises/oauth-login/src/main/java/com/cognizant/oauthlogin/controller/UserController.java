package com.cognizant.oauthlogin.controller;

import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/user")
    public Map<String, Object> user(@AuthenticationPrincipal OidcUser user) {

        return Map.of(
                "Name", user.getFullName(),
                "Email", user.getEmail(),
                "Subject", user.getSubject()
        );
    }
}