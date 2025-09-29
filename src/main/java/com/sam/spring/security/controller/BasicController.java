package com.sam.spring.security.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping(value = "/api/security-demo")
@SecurityRequirement(name = "Bearer Token")
public class BasicController {

    @GetMapping
    public String hello() {
        return "Hello, what's up";
    }

    @PreAuthorize(value = "hasRole('USER')")
    @GetMapping("/user")
    public String userEndPoint() {
        return "Hello User, what's up";
    }

    @PreAuthorize(value = "hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminEndPoint() {
        return "Hello Admin, what's up";
    }

    @GetMapping("/self")
    public String me(Principal principal) {
        return "Hello " + principal.getName();
    }
}
