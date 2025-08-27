package com.example.springbootapp.user.controller;

import com.example.springbootapp.user.dto.GuardianSignupReq;
import com.example.springbootapp.user.dto.LoginReq;
import com.example.springbootapp.user.dto.TokenResp;
import com.example.springbootapp.user.service.GuardianAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/guardian")
public class GuardianAuthController {

    @Autowired private GuardianAuthService service;

    @PostMapping("/signup")
    public void signup(@RequestBody @Valid GuardianSignupReq req) {
        service.signup(req);
    }

    @PostMapping("/login")
    public TokenResp login(@RequestBody @Valid LoginReq req) {
        return service.login(req);
    }
}
