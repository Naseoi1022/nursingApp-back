package com.example.springbootapp.user.service;

import com.example.springbootapp.auth.JwtProvider;
import com.example.springbootapp.user.dto.CaregiverSignupReq;
import com.example.springbootapp.user.dto.LoginReq;
import com.example.springbootapp.user.dto.TokenResp;
import com.example.springbootapp.user.entity.Caregiver;
import com.example.springbootapp.user.entity.CaregiverAccount;
import com.example.springbootapp.user.repository.CaregiverAccountRepository;
import com.example.springbootapp.user.repository.CaregiverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CaregiverAuthService {

    @Autowired private CaregiverRepository caregiverRepository;
    @Autowired private CaregiverAccountRepository accountRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtProvider jwtProvider;

    @Transactional
    public void signup(CaregiverSignupReq r) {
        // 아이디 중복 확인
        if (accountRepository.findByUsername(r.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "아이디가 이미 사용중입니다. 다른 아이디를 사용해주세요.");
        }

        // 전화번호 중복 확인
        if (r.getPhone() != null && !r.getPhone().trim().isEmpty()) {
            if (caregiverRepository.existsByPhone(r.getPhone())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "전화번호가 이미 등록되어 있습니다. 다른 전화번호를 사용해주세요.");
            }
        }

        // 직원코드 중복 확인
        if (r.getStaffCode() != null && !r.getStaffCode().trim().isEmpty()) {
            if (caregiverRepository.findByStaffCode(r.getStaffCode()).isPresent()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "직원코드가 이미 등록되어 있습니다. 다른 직원코드를 사용해주세요.");
            }
        }

        Caregiver c = new Caregiver();
        c.setName(r.getName());
        c.setPhone(r.getPhone());
        c.setStaffCode(r.getStaffCode());
        c.setInstitutionId(r.getInstitutionId());
        caregiverRepository.save(c);

        CaregiverAccount acc = new CaregiverAccount();
        acc.setCaregiverId(c.getCaregiverId());
        acc.setUsername(r.getUsername());
        acc.setPasswordHash(passwordEncoder.encode(r.getPassword()));

        try {
            accountRepository.save(acc);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "회원가입 중 오류가 발생했습니다. 입력 정보를 확인하고 다시 시도해주세요.");
        }
    }

    public TokenResp login(LoginReq r) {
        var acc = accountRepository.findByUsername(r.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "아이디가 없습니다."));
        if (!passwordEncoder.matches(r.getPassword(), acc.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "비밀번호가 올바르지 않습니다.");
        }
        String token = jwtProvider.createToken("CAREGIVER", acc.getCaregiverId(), r.getUsername());
        return new TokenResp(token);
    }
}
