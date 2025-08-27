package com.example.springbootapp.api.guardian;

import com.example.springbootapp.api.guardian.dto.GuardianHomeDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class GuardianHomeRepository {

    private final JdbcTemplate jdbc;

    public GuardianHomeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * 보호자 계정 username 기준으로
     * 환자 + 요양원 정보를 한 번에 조회
     */
    public GuardianHomeDto findHomeByUsername(String username) {
        final String sql = """
            SELECT  p.patient_id,
                    p.name  AS patient_name,
                    i.institution_id,
                    i.name  AS institution_name
            FROM guardian_account ga
            JOIN guardian g              ON g.guardian_id = ga.guardian_id
            LEFT JOIN patient p          ON p.guardian_id = g.guardian_id
            LEFT JOIN institution i      ON i.institution_id = p.institution_id
            WHERE ga.username = ?
            LIMIT 1
        """;

        return jdbc.query(sql, rs -> {
            if (rs.next()) {
                Long pid = (Long) rs.getObject("patient_id");     // null 가능
                Long iid = (Long) rs.getObject("institution_id"); // null 가능
                return new GuardianHomeDto(
                        pid,
                        rs.getString("patient_name"),
                        iid,
                        rs.getString("institution_name")
                );
            }
            return null; // 해당 username 없음
        }, username);
    }
}
