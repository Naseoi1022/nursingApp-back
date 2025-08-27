package com.example.springbootapp.user.service;

import com.example.springbootapp.auth.JwtProvider;
import com.example.springbootapp.user.dto.GuardianSignupReq;
import com.example.springbootapp.user.dto.LoginReq;
import com.example.springbootapp.user.dto.TokenResp;
import com.example.springbootapp.user.entity.Guardian;
import com.example.springbootapp.user.entity.GuardianAccount;
import com.example.springbootapp.user.repository.GuardianAccountRepository;
import com.example.springbootapp.user.repository.GuardianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GuardianAuthService {

    @Autowired private GuardianRepository guardianRepository;
    @Autowired private GuardianAccountRepository accountRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtProvider jwtProvider;

    @Transactional
    public void signup(GuardianSignupReq r) {
        // 아이디 중복 선확인
        if (accountRepository.findByUsername(r.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "아이디가 이미 사용중입니다. 다른 아이디를 사용해주세요.");
        }

        // 전화번호 중복 확인
        if (r.getPhone() != null && !r.getPhone().trim().isEmpty()) {
            if (guardianRepository.existsByPhone(r.getPhone())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "전화번호가 이미 등록되어 있습니다. 다른 전화번호를 사용해주세요.");
            }
        }

        // Guardian 먼저 생성
        Guardian g = new Guardian();
        g.setName(r.getName());
        g.setPhone(r.getPhone());
        g.setEmail(r.getEmail()); // nickname 대신 email 사용
        guardianRepository.save(g);

        // GuardianAccount 생성 (guardianId 연결)
        GuardianAccount acc = new GuardianAccount();
        acc.setGuardianId(g.getId());
        acc.setUsername(r.getUsername());
        acc.setPasswordHash(passwordEncoder.encode(r.getPassword())); // password를 passwordHash로 저장

        try {
            accountRepository.save(acc);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "회원가입 중 오류가 발생했습니다. 입력 정보를 확인하고 다시 시도해주세요.");
        }
    }

    public TokenResp login(LoginReq r) {
        var acc = accountRepository.findByUsername(r.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "아이디가 없습니다."));
        if (!passwordEncoder.matches(r.getPassword(), acc.getPasswordHash())) { // passwordHash 사용
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "비밀번호가 올바르지 않습니다.");
        }
        String token = jwtProvider.createToken("GUARDIAN", acc.getGuardianId(), r.getUsername());
        return new TokenResp(token);
    }
}
