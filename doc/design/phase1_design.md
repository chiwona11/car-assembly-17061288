# Phase 1 설계 — 프로젝트 구조 셋업

## 목표
리팩토링에 필요한 디렉토리 구조와 패키지 레이아웃을 만든다.
이후 모든 Phase는 이 구조 위에서 파일을 추가하는 방식으로 진행된다.

---

## 생성할 디렉토리 구조

```
assemblyCar/
├── src/
│   ├── domain/
│   ├── validator/
│   ├── service/
│   └── ui/
├── test/
│   ├── validator/
│   └── service/
├── doc/
│   ├── PLAN.md
│   ├── DESIGN.md
│   └── design/
│       ├── phase1_design.md   ← 현재 파일
│       └── (phase2_design.md ~ ...)
├── CLAUDE.md
└── Assemble.java          ← 레거시 (Phase 8에서 정리)
```

---

## 패키지 구성 근거

| 패키지 | 역할 | 포함될 클래스 |
|--------|------|--------------|
| `domain` | 도메인 모델 (순수 데이터) | CarType, Engine, BrakeSystem, SteeringSystem, Car |
| `validator` | 조립 제한 조건 검증 | AssemblyValidator, ValidationResult |
| `service` | 비즈니스 로직 | AssemblyService |
| `ui` | 콘솔 입출력 | ConsoleUI |
| (루트) | 진입점 | Main |

---

## 작업 목록

- [ ] `src/domain/` 디렉토리 생성
- [ ] `src/validator/` 디렉토리 생성
- [ ] `src/service/` 디렉토리 생성
- [ ] `src/ui/` 디렉토리 생성
- [ ] `test/validator/` 디렉토리 생성
- [ ] `test/service/` 디렉토리 생성

---

## 완료 기준
- 위 디렉토리 구조가 모두 존재한다.
- 각 디렉토리에 `.gitkeep` 파일을 두어 빈 디렉토리도 git에서 추적 가능하게 한다.
