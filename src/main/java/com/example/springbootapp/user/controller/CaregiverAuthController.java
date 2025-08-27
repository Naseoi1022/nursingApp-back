package com.example.springbootapp.user.controller;

import com.example.springbootapp.user.dto.CaregiverSignupReq;
import com.example.springbootapp.user.dto.LoginReq;
import com.example.springbootapp.user.dto.TokenResp;
import com.example.springbootapp.user.service.CaregiverAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/caregiver")
public class CaregiverAuthController {

    @Autowired private CaregiverAuthService service;

    @PostMapping("/signup")
    public void signup(@RequestBody @Valid CaregiverSignupReq req) {
        service.signup(req);
    }

    @PostMapping("/login")
    public TokenResp login(@RequestBody @Valid LoginReq req) {
        return service.login(req);
    }
}
