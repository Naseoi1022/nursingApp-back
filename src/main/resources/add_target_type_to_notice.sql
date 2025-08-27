-- notice 테이블에 target_type 필드 추가
-- 공지대상을 구분하기 위한 필드 (전체/직원)

USE nursing_app;

-- notice 테이블에 target_type 컬럼 추가
ALTER TABLE `notice` 
ADD COLUMN `target_type` ENUM('all', 'staff') DEFAULT 'all' COMMENT '공지대상: all(전체), staff(직원)' AFTER `content`;

-- 기존 데이터는 모두 '전체'로 설정
UPDATE `notice` SET `target_type` = 'all' WHERE `target_type` IS NULL;

-- 인덱스 추가
ALTER TABLE `notice` ADD INDEX `idx_notice_target_type` (`target_type`);

-- 테이블 구조 확인
DESCRIBE `notice`;

