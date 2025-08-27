package com.example.springbootapp.user.dto;

/** 로그인 성공 응답 DTO (JWT 토큰 반환) */
public class TokenResp {
    private String token;

    public TokenResp() {}
    public TokenResp(String token) { this.token = token; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
