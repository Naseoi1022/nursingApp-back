-- CodeRelief Nursing App 데이터베이스 스키마 생성
-- 데이터베이스: nursing_app
-- 사용자: nursing

-- 데이터베이스 생성 (필요시)
-- CREATE DATABASE IF NOT EXISTS nursing_app CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
-- USE nursing_app;

-- 1. 요양원 기관 테이블
CREATE TABLE IF NOT EXISTS institutions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '기관명',
    address TEXT NOT NULL COMMENT '주소',
    phone VARCHAR(20) NOT NULL COMMENT '전화번호',
    description TEXT COMMENT '기관 설명',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='요양원 기관 정보';

-- 2. 보호자 계정 테이블
CREATE TABLE IF NOT EXISTS guardian_accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '아이디',
    password VARCHAR(255) NOT NULL COMMENT '비밀번호 (암호화)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='보호자 계정 정보';

-- 3. 보호자 개인정보 테이블
CREATE TABLE IF NOT EXISTS guardians (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL COMMENT '계정 ID',
    name VARCHAR(50) NOT NULL COMMENT '실명',
    nickname VARCHAR(50) COMMENT '닉네임',
    phone VARCHAR(20) NOT NULL COMMENT '전화번호',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id) REFERENCES guardian_accounts(id) ON DELETE CASCADE,
    INDEX idx_account_id (account_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='보호자 개인정보';

-- 4. 요양원 직원 계정 테이블
CREATE TABLE IF NOT EXISTS caregiver_accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '아이디',
    password VARCHAR(255) NOT NULL COMMENT '비밀번호 (암호화)',
    institution_code VARCHAR(20) NOT NULL COMMENT '기관코드',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_institution_code (institution_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='요양원 직원 계정 정보';

-- 5. 요양원 직원 개인정보 테이블
CREATE TABLE IF NOT EXISTS caregivers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL COMMENT '계정 ID',
    name VARCHAR(50) NOT NULL COMMENT '실명',
    nickname VARCHAR(50) COMMENT '닉네임',
    phone VARCHAR(20) NOT NULL COMMENT '전화번호',
    institution_id BIGINT NOT NULL COMMENT '소속 기관 ID',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id) REFERENCES caregiver_accounts(id) ON DELETE CASCADE,
    FOREIGN KEY (institution_id) REFERENCES institutions(id) ON DELETE CASCADE,
    INDEX idx_account_id (account_id),
    INDEX idx_institution_id (institution_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='요양원 직원 개인정보';

-- 6. 환자/수급자 테이블
CREATE TABLE IF NOT EXISTS patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '환자명',
    age INT COMMENT '나이',
    gender CHAR(1) COMMENT '성별 (M/F)',
    room_number VARCHAR(20) COMMENT '방 호수',
    guardian_id BIGINT NOT NULL COMMENT '보호자 ID',
    caregiver_id BIGINT COMMENT '담당 요양보호사 ID',
    institution_id BIGINT NOT NULL COMMENT '소속 기관 ID',
    health_status VARCHAR(50) DEFAULT '양호' COMMENT '건강상태',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (guardian_id) REFERENCES guardians(id) ON DELETE CASCADE,
    FOREIGN KEY (caregiver_id) REFERENCES caregivers(id) ON DELETE SET NULL,
    FOREIGN KEY (institution_id) REFERENCES institutions(id) ON DELETE CASCADE,
    INDEX idx_guardian_id (guardian_id),
    INDEX idx_caregiver_id (caregiver_id),
    INDEX idx_institution_id (institution_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='환자/수급자 정보';

-- 7. 공지사항 테이블
CREATE TABLE IF NOT EXISTS notices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL COMMENT '제목',
    content TEXT NOT NULL COMMENT '내용',
    author_id BIGINT NOT NULL COMMENT '작성자 ID',
    author_type ENUM('guardian', 'caregiver') NOT NULL COMMENT '작성자 유형',
    institution_id BIGINT NOT NULL COMMENT '소속 기관 ID',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (institution_id) REFERENCES institutions(id) ON DELETE CASCADE,
    INDEX idx_author_id (author_id),
    INDEX idx_author_type (author_type),
    INDEX idx_institution_id (institution_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='공지사항';

-- 8. 채팅 메시지 테이블 (향후 확장용)
CREATE TABLE IF NOT EXISTS chat_messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id BIGINT NOT NULL COMMENT '발신자 ID',
    sender_type ENUM('guardian', 'caregiver') NOT NULL COMMENT '발신자 유형',
    receiver_id BIGINT NOT NULL COMMENT '수신자 ID',
    receiver_type ENUM('guardian', 'caregiver') NOT NULL COMMENT '수신자 유형',
    message TEXT NOT NULL COMMENT '메시지 내용',
    message_type ENUM('text', 'image', 'file') DEFAULT 'text' COMMENT '메시지 유형',
    is_read BOOLEAN DEFAULT FALSE COMMENT '읽음 여부',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_sender (sender_id, sender_type),
    INDEX idx_receiver (receiver_id, receiver_type),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='채팅 메시지';

-- 9. 일정 관리 테이블 (향후 확장용)
CREATE TABLE IF NOT EXISTS schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL COMMENT '일정 제목',
    description TEXT COMMENT '일정 설명',
    start_time DATETIME NOT NULL COMMENT '시작 시간',
    end_time DATETIME COMMENT '종료 시간',
    patient_id BIGINT COMMENT '관련 환자 ID',
    caregiver_id BIGINT COMMENT '담당 요양보호사 ID',
    institution_id BIGINT NOT NULL COMMENT '소속 기관 ID',
    schedule_type ENUM('consultation', 'visit', 'medical', 'other') DEFAULT 'other' COMMENT '일정 유형',
    status ENUM('scheduled', 'in_progress', 'completed', 'cancelled') DEFAULT 'scheduled' COMMENT '일정 상태',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE SET NULL,
    FOREIGN KEY (caregiver_id) REFERENCES caregivers(id) ON DELETE SET NULL,
    FOREIGN KEY (institution_id) REFERENCES institutions(id) ON DELETE CASCADE,
    INDEX idx_patient_id (patient_id),
    INDEX idx_caregiver_id (caregiver_id),
    INDEX idx_institution_id (institution_id),
    INDEX idx_start_time (start_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='일정 관리';

-- 테이블 생성 확인
SHOW TABLES;

-- 테이블 구조 확인
DESCRIBE institutions;
DESCRIBE guardian_accounts;
DESCRIBE guardians;
DESCRIBE caregiver_accounts;
DESCRIBE caregivers;
DESCRIBE patients;
DESCRIBE notices;
DESCRIBE chat_messages;
DESCRIBE schedules;
