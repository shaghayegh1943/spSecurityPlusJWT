package com.mars.spsec.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/")
public class greetings {

    @GetMapping
    public ResponseEntity<String> greetings(HttpServletRequest request) {
        return ResponseEntity.ok("Hello World " + request.getSession().getId());
    }
}
