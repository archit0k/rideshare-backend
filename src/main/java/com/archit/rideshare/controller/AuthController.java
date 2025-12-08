package com.archit.rideshare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.archit.rideshare.dto.AuthRes;
import com.archit.rideshare.dto.LoginReq;
import com.archit.rideshare.dto.RegReq;
import com.archit.rideshare.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authSvc;

    public AuthController(AuthService authSvc) {
        this.authSvc = authSvc;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegReq req) {
        authSvc.register(req);
        return ResponseEntity.ok("user registered");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthRes> login(@Valid @RequestBody LoginReq req) {
        return ResponseEntity.ok(authSvc.login(req));
    }
}
