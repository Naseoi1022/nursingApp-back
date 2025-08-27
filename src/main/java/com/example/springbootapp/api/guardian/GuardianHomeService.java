package com.example.springbootapp.api.guardian;

import com.example.springbootapp.api.guardian.dto.GuardianHomeDto;
import org.springframework.stereotype.Service;

@Service
public class GuardianHomeService {
    private final GuardianHomeRepository repo;

    public GuardianHomeService(GuardianHomeRepository repo) {
        this.repo = repo;
    }

    public GuardianHomeDto getHome(String username) {
        return repo.findHomeByUsername(username);
    }
}
