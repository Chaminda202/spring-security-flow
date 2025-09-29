package com.sam.spring.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/security-demo")
public class BasicController {

    @GetMapping
    public String hello() {
        return "Hello, what's up";
    }
}
