package com.example.springbootapp.api.guardian;

import com.example.springbootapp.api.guardian.dto.GuardianHomeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/guardian")
public class GuardianHomeController {

    private final GuardianHomeService service;

    public GuardianHomeController(GuardianHomeService service) {
        this.service = service;
    }

    /** 보호자만 접근 */
    @GetMapping("/home")
    @PreAuthorize("hasRole('GUARDIAN')")
    public ResponseEntity<?> home(Authentication auth) {
        String username = auth.getName(); // JWT에서 온 username
        GuardianHomeDto dto = service.getHome(username);
        // 사용자/환자 연결이 아직 없어도 200과 null 필드들로 응답
        return ResponseEntity.ok(dto == null
                ? new GuardianHomeDto(null, null, null, null)
                : dto);
    }
}
