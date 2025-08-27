# 🗄️ CodeRelief 데이터베이스 설정 가이드

## 📋 **필요 사항**

- MySQL 8.0 이상
- MySQL Workbench 또는 MySQL Command Line Client
- 데이터베이스 접근 권한

## 🚀 **1단계: MySQL 데이터베이스 생성**

### MySQL Command Line에서 실행:

```sql
-- MySQL에 root로 접속
mysql -u root -p

-- 데이터베이스 생성
CREATE DATABASE nursing_app CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 사용자 생성 및 권한 부여
CREATE USER 'nursing'@'localhost' IDENTIFIED BY 'Nursing!2025';
GRANT ALL PRIVILEGES ON nursing_app.* TO 'nursing'@'localhost';
FLUSH PRIVILEGES;

-- 데이터베이스 선택
USE nursing_app;
```

### 또는 MySQL Workbench에서:
1. **Server** → **Data Import**
2. **Import from Self-Contained File** 선택
3. `schema.sql` 파일 선택
4. **Default Target Schema**에 `nursing_app` 입력
5. **Start Import** 클릭

## 🏗️ **2단계: 테이블 스키마 생성**

### 방법 1: SQL 파일 실행
```bash
# MySQL Command Line에서
mysql -u nursing -p nursing_app < src/main/resources/schema.sql
```

### 방법 2: 직접 실행
MySQL Workbench나 Command Line에서 `schema.sql` 파일의 내용을 복사해서 실행

## 📊 **3단계: 초기 데이터 삽입**

### 방법 1: SQL 파일 실행
```bash
# MySQL Command Line에서
mysql -u nursing -p nursing_app < src/main/resources/data.sql
```

### 방법 2: 직접 실행
MySQL Workbench나 Command Line에서 `data.sql` 파일의 내용을 복사해서 실행

## 🔍 **4단계: 데이터 확인**

```sql
-- 테이블 목록 확인
SHOW TABLES;

-- 각 테이블의 데이터 개수 확인
SELECT 'Institutions' as table_name, COUNT(*) as count FROM institutions
UNION ALL
SELECT 'Guardian Accounts', COUNT(*) FROM guardian_accounts
UNION ALL
SELECT 'Guardians', COUNT(*) FROM guardians
UNION ALL
SELECT 'Caregiver Accounts', COUNT(*) FROM caregiver_accounts
UNION ALL
SELECT 'Caregivers', COUNT(*) FROM caregivers
UNION ALL
SELECT 'Patients', COUNT(*) FROM patients
UNION ALL
SELECT 'Notices', COUNT(*) FROM notices;

-- 테스트 로그인 정보 확인
SELECT 'Guardian Accounts' as type, username, 'password' as password FROM guardian_accounts
UNION ALL
SELECT 'Caregiver Accounts', username, 'password' FROM caregiver_accounts;
```

## 🧪 **테스트 계정 정보**

### 보호자 계정:
- **guardian1** / password
- **guardian2** / password  
- **guardian3** / password

### 요양원 직원 계정:
- **caregiver1** / password (기관코드: NURS001)
- **caregiver2** / password (기관코드: NURS001)
- **caregiver3** / password (기관코드: NURS002)

## ⚠️ **주의사항**

1. **프로덕션 환경**에서는 `data.sql`의 DELETE 문을 주의해서 사용
2. **비밀번호**는 BCrypt로 암호화되어 있음 (테스트용: 'password')
3. **기관코드**는 실제 운영시 보안을 위해 변경 필요
4. **외래키 제약조건**이 설정되어 있어 삭제 순서 주의

## 🔧 **문제 해결**

### 오류: "Access denied for user 'nursing'@'localhost'"
```sql
-- root로 접속해서 권한 재설정
GRANT ALL PRIVILEGES ON nursing_app.* TO 'nursing'@'localhost';
FLUSH PRIVILEGES;
```

### 오류: "Table already exists"
```sql
-- 기존 테이블 삭제 후 재생성
DROP TABLE IF EXISTS notices, patients, caregivers, guardians, caregiver_accounts, guardian_accounts, institutions;
-- schema.sql 다시 실행
```

### 오류: "Foreign key constraint fails"
```sql
-- 외래키 제약조건 비활성화
SET FOREIGN_KEY_CHECKS = 0;
-- 데이터 삽입 후
SET FOREIGN_KEY_CHECKS = 1;
```

## 📱 **Spring Boot 연동 확인**

애플리케이션 실행 후 다음 엔드포인트로 테스트:

- `GET /api/health` - 서버 상태 확인
- `GET /api/guardian/home` - 보호자 홈 데이터
- `POST /api/auth/login` - 로그인 테스트

## 🎯 **다음 단계**

1. **Spring Boot 애플리케이션 실행**
2. **Android 앱에서 로그인 테스트**
3. **API 엔드포인트별 기능 테스트**
4. **실제 데이터로 교체**

---

**📝 참고**: 모든 SQL 파일은 `src/main/resources/` 폴더에 위치하며, Spring Boot에서 자동으로 인식됩니다.





