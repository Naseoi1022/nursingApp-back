-- CodeRelief Nursing App 초기 데이터 삽입 스크립트
-- 데이터베이스: nursing_app
-- 사용자: nursing

USE nursing_app;

-- 기존 데이터 삭제 (주의: 프로덕션에서는 사용하지 마세요)
-- DELETE FROM notices;
-- DELETE FROM patients;
-- DELETE FROM caregivers;
-- DELETE FROM guardians;
-- DELETE FROM caregiver_accounts;
-- DELETE FROM guardian_accounts;

-- 1. 요양원 기관 데이터
INSERT INTO institutions (id, name, address, phone, description, created_at, updated_at) VALUES
(1, '안심요양원 본점', '서울특별시 강남구 테헤란로 123', '02-1234-5678', '안전하고 따뜻한 요양 서비스', NOW(), NOW()),
(2, '안심요양원 분점', '서울특별시 서초구 서초대로 456', '02-2345-6789', '전문적인 요양 케어', NOW(), NOW()),
(3, '행복요양원', '경기도 성남시 분당구 정자로 789', '031-3456-7890', '가족같은 요양원', NOW(), NOW());

-- 2. 보호자 계정 데이터
INSERT INTO guardian_accounts (id, username, password, created_at, updated_at) VALUES
(1, 'guardian1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', NOW(), NOW()), -- password: password
(2, 'guardian2', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', NOW(), NOW()),
(3, 'guardian3', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', NOW(), NOW());

-- 3. 보호자 개인정보 데이터
INSERT INTO guardians (id, account_id, name, nickname, phone, created_at, updated_at) VALUES
(1, 1, '김철수', '아빠', '010-1111-1111', NOW(), NOW()),
(2, 2, '이영희', '엄마', '010-2222-2222', NOW(), NOW()),
(3, 3, '박민수', '아들', '010-3333-3333', NOW(), NOW());

-- 4. 요양원 직원 계정 데이터
INSERT INTO caregiver_accounts (id, username, password, institution_code, created_at, updated_at) VALUES
(1, 'caregiver1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'NURS001', NOW(), NOW()),
(2, 'caregiver2', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'NURS001', NOW(), NOW()),
(3, 'caregiver3', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'NURS002', NOW(), NOW());

-- 5. 요양원 직원 개인정보 데이터
INSERT INTO caregivers (id, account_id, name, nickname, phone, institution_id, created_at, updated_at) VALUES
(1, 1, '김요양', '김선생님', '010-4444-4444', 1, NOW(), NOW()),
(2, 2, '이요양', '이선생님', '010-5555-5555', 1, NOW(), NOW()),
(3, 3, '박요양', '박선생님', '010-6666-6666', 2, NOW(), NOW());

-- 6. 환자/수급자 데이터
INSERT INTO patients (id, name, age, gender, room_number, guardian_id, caregiver_id, institution_id, health_status, created_at, updated_at) VALUES
(1, '김할머니', 85, 'F', '101호', 1, 1, 1, '양호', NOW(), NOW()),
(2, '이할아버지', 78, 'M', '102호', 2, 1, 1, '양호', NOW(), NOW()),
(3, '박할머니', 82, 'F', '201호', 3, 2, 1, '주의', NOW(), NOW()),
(4, '최할아버지', 79, 'M', '202호', 1, 3, 2, '양호', NOW(), NOW()),
(5, '정할머니', 88, 'F', '301호', 2, 3, 2, '양호', NOW(), NOW());

-- 7. 공지사항 데이터
INSERT INTO notices (id, title, content, author_id, author_type, institution_id, created_at, updated_at) VALUES
(1, '요양원 운영시간 안내', '평일: 08:00-18:00\n주말: 09:00-17:00\n공휴일: 09:00-16:00', 1, 'caregiver', 1, NOW(), NOW()),
(2, '식단 변경 안내', '다음 주부터 식단이 변경됩니다.\n자세한 내용은 첨부파일을 참고해주세요.', 2, 'caregiver', 1, NOW(), NOW()),
(3, '면회 시간 조정', '코로나19 예방을 위해 면회 시간을 조정합니다.\n평일 14:00-16:00만 가능합니다.', 3, 'caregiver', 2, NOW(), NOW()),
(4, '건강검진 안내', '월요일 오전에 건강검진이 있습니다.\n식사 전에 진행됩니다.', 1, 'caregiver', 1, NOW(), NOW()),
(5, '소독 작업 안내', '금요일 오후에 전체 소독 작업이 있습니다.\n불편을 드려 죄송합니다.', 2, 'caregiver', 1, NOW(), NOW());

-- 8. 테스트용 로그인 정보 (실제 운영시에는 제거)
-- 보호자: guardian1/password, guardian2/password, guardian3/password
-- 요양원 직원: caregiver1/password, caregiver2/password, caregiver3/password

-- 데이터 확인 쿼리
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
