# CLAUDE.md — assemblyCar 프로젝트

## 프로젝트 개요
절차지향식으로 작성된 차량 조립 시뮬레이터(Assemble.java)를 객체지향 설계로 리팩토링하는 프로젝트.

## 작업 브랜치
- 리팩토링 작업은 `feature-refactoring` 브랜치에서 진행
- 완료 후 `main`으로 머지

## 언어 및 환경
- Java (JDK 버전 제한 없음, 최소 Java 8 이상 문법 사용 가능)
- 빌드 도구 없음 (IntelliJ IDEA 프로젝트)
- 테스트 프레임워크: JUnit 5

## 디렉토리 구조 (리팩토링 후 목표)
```
assemblyCar/
├── src/
│   ├── domain/
│   │   ├── CarType.java          # 차량 타입 enum
│   │   ├── Engine.java           # 엔진 enum
│   │   ├── BrakeSystem.java      # 제동장치 enum
│   │   ├── SteeringSystem.java   # 조향장치 enum
│   │   └── Car.java              # 완성 차량 도메인 객체
│   ├── validator/
│   │   └── AssemblyValidator.java  # 조립 제한 조건 검증
│   ├── service/
│   │   └── AssemblyService.java    # 조립 비즈니스 로직
│   ├── ui/
│   │   └── ConsoleUI.java          # 콘솔 입출력 처리
│   └── Main.java                   # 진입점
├── test/
│   ├── validator/
│   │   └── AssemblyValidatorTest.java
│   └── service/
│       └── AssemblyServiceTest.java
└── doc/
    ├── PLAN.md
    ├── DESIGN.md
    └── design/
        ├── phase1_design.md
        └── phaseN_design.md
```

## 코딩 규칙
- 모든 도메인 값은 `enum`으로 표현 (매직넘버 금지)
- `static` 메서드 최소화 — 비즈니스 로직은 인스턴스 메서드로
- 검증 로직은 `AssemblyValidator`에만 존재 (중복 금지)
- 테스트 가능한 구조 유지 (UI와 로직 분리)
- 주석은 WHY가 명확히 필요한 경우에만 작성

## 테스트 커버리지 정책
- **목표: Line Coverage 100%**
- 측정 도구: IntelliJ IDEA 내장 Coverage Runner (JaCoCo 엔진)
- 측정 대상: `src/` 하위 전체 (단, `ConsoleUI`는 UI 특성상 제외 가능)
- 커버리지 확인 방법: IntelliJ에서 "Run with Coverage" 실행 후 리포트 확인
- **커버리지 100% 미달 시 Phase 7 완료로 인정하지 않는다**
- 신규 클래스 추가 시 반드시 대응하는 테스트 케이스도 함께 작성

## 제한 조건 (도메인 규칙)
1. Bosch 제동장치 → 조향장치도 반드시 Bosch
2. Continental 제동장치 → Sedan 불가
3. TOYOTA 엔진 → SUV 불가
4. WIA 엔진 → Truck 불가
5. Mando 제동장치 → Truck 불가
