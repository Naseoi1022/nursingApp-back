# 데이터베이스 업데이트 가이드

## 공지대상 구분 기능 추가

### 1. MySQL에 접속
```bash
mysql -u nursing -p
```

### 2. 데이터베이스 선택
```sql
USE nursing_app;
```

### 3. notice 테이블에 target_type 필드 추가
```sql
-- notice 테이블에 target_type 컬럼 추가
ALTER TABLE `notice` 
ADD COLUMN `target_type` ENUM('all', 'staff') DEFAULT 'all' COMMENT '공지대상: all(전체), staff(직원)' AFTER `content`;

-- 기존 데이터는 모두 '전체'로 설정
UPDATE `notice` SET `target_type` = 'all' WHERE `target_type` IS NULL;

-- 인덱스 추가
ALTER TABLE `notice` ADD INDEX `idx_notice_target_type` (`target_type`);
```

### 4. 테이블 구조 확인
```sql
DESCRIBE `notice`;
```

### 5. 기존 데이터 확인
```sql
SELECT notice_id, title, target_type, created_at FROM `notice`;
```

## 기능 설명

### 공지대상 구분
- **전체 (ALL)**: 보호자와 직원 모두가 볼 수 있는 공지사항
- **직원 (STAFF)**: 직원만 볼 수 있는 공지사항

### 사용자별 공지사항 표시
- **보호자**: 전체 공지사항만 표시
- **요양원 직원**: 전체 + 직원 공지사항 모두 표시

### 공지사항 작성 시
- 요양원 직원이 공지사항 작성 시 "전체" 또는 "직원" 선택 가능
- 기본값은 "전체"로 설정

