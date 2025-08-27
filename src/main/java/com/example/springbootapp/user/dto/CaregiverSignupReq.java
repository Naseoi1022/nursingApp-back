package com.example.springbootapp.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 요양보호사 회원가입 요청 DTO
 * - name, username, password, staffCode 필수
 * - institutionId는 선택(기관 미정 상태 고려) → 있으면 양수여야 함(컨트롤러/서비스에서 체크)
 */
public class CaregiverSignupReq {

    @NotBlank(message = "이름은 필수입니다.")
    @Size(max = 100, message = "이름은 100자 이하여야 합니다.")
    private String name;

    @Size(max = 50, message = "전화번호는 50자 이하여야 합니다.")
    private String phone; // 선택

    @NotBlank(message = "직원코드는 필수입니다.")
    @Size(max = 50, message = "직원코드는 50자 이하여야 합니다.")
    private String staffCode;

    // 선택(없을 수 있음) - 숫자 범위 체크는 서비스에서 처리
    private Long institutionId;

    @NotBlank(message = "아이디는 필수입니다.")
    @Size(max = 50, message = "아이디는 50자 이하여야 합니다.")
    private String username;

    @NotBlank(message = "비밀번호는 필수입니다.")
    @Size(min = 8, max = 100, message = "비밀번호는 8~100자여야 합니다.")
    private String password;

    public CaregiverSignupReq() {}

    public CaregiverSignupReq(String name, String phone, String staffCode, Long institutionId,
                              String username, String password) {
        this.name = name;
        this.phone = phone;
        this.staffCode = staffCode;
        this.institutionId = institutionId;
        this.username = username;
        this.password = password;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStaffCode() { return staffCode; }
    public void setStaffCode(String staffCode) { this.staffCode = staffCode; }

    public Long getInstitutionId() { return institutionId; }
    public void setInstitutionId(Long institutionId) { this.institutionId = institutionId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
