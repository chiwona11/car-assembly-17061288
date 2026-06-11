# PLAN.md — 리팩토링 실행 계획

## 진행 단계
Explore → **Plan** → Action → Commit

---

## 문서 구조
```
doc/
├── PLAN.md              ← 전체 계획 (현재 파일)
├── DESIGN.md            ← 전체 아키텍처 설계
└── design/
    ├── phase1_design.md
    ├── phase2_design.md
    ├── phase3_design.md
    ├── phase4_design.md
    ├── phase5_design.md
    ├── phase6_design.md
    ├── phase7_design.md
    └── phase8_design.md
```

> 각 Phase는 **설계 파일 작성 → Action(구현) → Commit** 순서로 진행한다.

---

## Phase 1. 프로젝트 구조 셋업
- 설계: `doc/design/phase1_design.md`
- [ ] `src/domain/`, `src/validator/`, `src/service/`, `src/ui/` 디렉토리 생성
- [ ] `test/validator/`, `test/service/` 디렉토리 생성
- [ ] 빈 디렉토리는 `.gitkeep`으로 git 추적

---

## Phase 2. 도메인 모델 구현 (`src/domain/`)
- 설계: `doc/design/phase2_design.md`
- [ ] `CarType.java` — Sedan, SUV, Truck enum (displayName 포함)
- [ ] `Engine.java` — GM, TOYOTA, WIA, BROKEN enum (displayName 포함)
- [ ] `BrakeSystem.java` — MANDO, CONTINENTAL, BOSCH enum (displayName 포함)
- [ ] `SteeringSystem.java` — BOSCH, MOBIS enum (displayName 포함)
- [ ] `Car.java` — CarType, Engine, BrakeSystem, SteeringSystem를 필드로 갖는 도메인 객체

---

## Phase 3. 검증 로직 구현 (`src/validator/`)
- 설계: `doc/design/phase3_design.md`
- [ ] `ValidationResult.java` — 검증 결과 (passed, message)
- [ ] `AssemblyValidator.java` — 5가지 제한 조건 검사, 중복 로직 단일화

---

## Phase 4. 서비스 레이어 구현 (`src/service/`)
- 설계: `doc/design/phase4_design.md`
- [ ] `AssemblyService.java`
  - `assemble()` — Car 객체 생성
  - `run()` — 주행 가능 여부 확인 (고장난 엔진 포함)
  - `test()` — 부품 조합 유효성 검사

---

## Phase 5. UI 레이어 구현 (`src/ui/`)
- 설계: `doc/design/phase5_design.md`
- [ ] `ConsoleUI.java` — 메뉴 출력, 입력 수신, step 기반 흐름 관리

---

## Phase 6. 진입점 구현
- 설계: `doc/design/phase6_design.md`
- [ ] `Main.java` — ConsoleUI 생성 및 실행

---

## Phase 7. 유닛 테스트 작성 (`test/`)
- 설계: `doc/design/phase7_design.md`
- [ ] `AssemblyValidatorTest.java` — 제한 조건 FAIL 5개 + PASS 3개 이상
- [ ] `AssemblyServiceTest.java` — assemble / run / test 동작 검증
- [ ] IntelliJ "Run with Coverage" 실행 → Line Coverage 100% 확인
- [ ] 커버리지 미달 분기 추가 테스트 작성 후 재측정

---

## Phase 8. 레거시 파일 정리
- 설계: `doc/design/phase8_design.md`
- [ ] 루트의 `Assemble.java` 삭제 또는 보관 처리

---

## 완료 기준
- [ ] 레거시와 동일한 UX (메뉴 흐름, 에러 메시지 형태)
- [ ] 검증 로직이 단일 클래스에 집중되어 중복 없음
- [ ] 새 차량 타입/부품 추가 시 enum 한 곳만 수정하면 됨
- [ ] 유닛 테스트 전체 PASS
- [ ] **Line Coverage 100%** (IntelliJ Coverage Runner 기준, ConsoleUI 제외)
- [ ] 매직넘버 없음
