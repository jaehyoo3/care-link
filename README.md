# 🐾 Pet-Master: 실시간 전문가 매칭 플랫폼

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Gradle](https://img.shields.io/badge/Gradle-9.5-blue)](https://gradle.org/)

Pet-Master는 **반려견주와 전문 케어 인력(훈련사, 펫시터)을 실시간으로 연결**하는 매칭 시스템입니다. 
단순한 게시판 형태를 넘어, 고도화된 백엔드 기술을 통해 매칭의 **실시간성**과 **데이터 정합성**을 보장합니다.

---

## 🏗️ 멀티 모듈 설계 (Multi-Module Architecture)

시스템의 확장성과 유지보수성을 위해 4개의 모듈로 분리하여 설계되었습니다.

| 모듈명 | 역할 및 설명 |
| :--- | :--- |
| **`module-core`** | 유저/전문가 프로필, 매칭 이력, 리뷰 엔티티 및 공용 도메인 로직 |
| **`module-api`** | 서비스 탐색, Redis 기반 주변 전문가 검색, 견적 요청 및 예약 관리 |
| **`module-socket`** | STOMP 기반 1:1 채팅 및 실시간 위치/진행 상황 공유 스트리밍 |
| **`module-batch`** | 전문가 등급 산정(Ranking), 활동 통계 및 주간 대금 정산 처리 |

---

## 🛠️ 핵심 기술 활용 (Core Backend Tech)

### 1. Redis를 활용한 매칭 및 동시성 제어
*   **분산 락 (Redisson):** 인기 전문가의 한정된 상담 예약 시 발생하는 레이스 컨디션을 방지하여 데이터 정합성을 유지합니다.
*   **GEO 자료구조:** Redis GEO를 활용하여 사용자의 위치 기준 **반경 3km 이내**의 가용한 전문가를 실시간으로 조회합니다.

### 2. WebSocket 기반 실시간 관제
*   **1:1 실시간 채팅:** 견적 제안 및 상담을 위한 STOMP 웹소켓 채팅방을 구현합니다.
*   **실시간 케어 중계:** 산책 중인 시터의 GPS 좌표를 실시간으로 스트리밍하여 보호자에게 시각적 안심 서비스를 제공합니다.

### 3. Spring Batch 데이터 가공
*   **랭킹 자동 갱신:** 매일 밤 리뷰 점수와 응답 속도를 집계하여 전문가 노출 순위를 자동 갱신합니다.
*   **정산 시스템:** 서비스 완료 건에 대해 주 단위 대금 정산 데이터를 생성하고 관리합니다.

---

## 📅 개발 로드맵 (2-Week Roadmap)

- [x] **1주차: 핵심 기반 구축**
  - 전문가 검색 API 개발
  - Redis 기반 동시성 테스트 및 검증
- [ ] **2주차: 실시간성 강화**
  - 웹소켓 채팅 채널 구축
  - Spring Batch 정산 및 랭킹 로직 구현

---

## 💻 Tech Stack

### 🚀 Backend
- **Core:** Java 17, Spring Boot 3.3
- **ORM:** JPA, QueryDSL 7.0
- **Communication:** WebSocket (STOMP)

### 💾 Data & Infrastructure
- **RDB:** MariaDB
- **NoSQL:** Redis (Redisson)
- **Build:** Gradle 9.5

---
