package com.example.Demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
public class RoleTestController {
    @GetMapping("/user")
    public String user(Authentication auth) {
        return "User content for: " + auth.getName();
    }

    @GetMapping("/admin")
    public String admin(Authentication auth) {
        return "Admin content for: " + auth.getName();
    }

    @GetMapping("/manager")
    public String manager(Authentication auth) {
        return "Manager content for: " + auth.getName();
    }
}
