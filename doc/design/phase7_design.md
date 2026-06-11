# Phase 7 설계 — 유닛 테스트 작성

## 목표
`src/` 전체 Line Coverage 100%를 달성한다. (ConsoleUI 제외)
테스트 프레임워크: JUnit 5

---

## 생성 파일 목록

| 파일 | 대상 클래스 |
|------|------------|
| `test/validator/ValidationResultTest.java` | `ValidationResult` |
| `test/validator/AssemblyValidatorTest.java` | `AssemblyValidator` |
| `test/service/AssemblyServiceTest.java` | `AssemblyService` |

---

## Coverage 100% 달성 전략

### 커버리지 대상 클래스별 커버 포인트

| 클래스 | 커버해야 할 포인트 |
|--------|------------------|
| `CarType` | 3개 값 모두 사용 (SEDAN, SUV, TRUCK) |
| `Engine` | 4개 값 모두 사용 (GM, TOYOTA, WIA, BROKEN) |
| `BrakeSystem` | 3개 값 모두 사용 (MANDO, CONTINENTAL, BOSCH) |
| `SteeringSystem` | 2개 값 모두 사용 (BOSCH, MOBIS) |
| `Car` | 생성자, 4개 getter, `toString()` |
| `ValidationResult` | `pass()`, `fail()`, `isPassed()`, `getMessage()` |
| `AssemblyValidator` | 5가지 FAIL 분기 + PASS 분기 |
| `AssemblyService` | `assemble()`, `run()` 3분기, `test()` 2분기 |

---

## 상세 테스트 케이스 설계

### ValidationResultTest.java
```java
@Test void pass_isPassed_true()       // pass() → isPassed() == true
@Test void pass_message_contains_PASS // pass() → getMessage() PASS 문자열 포함
@Test void fail_isPassed_false()       // fail() → isPassed() == false
@Test void fail_message_equals()       // fail(msg) → getMessage() == msg
```

---

### AssemblyValidatorTest.java

#### FAIL 케이스 — 제한 조건 5가지
```java
@Test void sedan_continental_fail()
// Sedan + CONTINENTAL 제동장치 → FAIL

@Test void suv_toyota_fail()
// SUV + TOYOTA 엔진 → FAIL

@Test void truck_wia_fail()
// Truck + WIA 엔진 → FAIL

@Test void truck_mando_fail()
// Truck + MANDO 제동장치 → FAIL

@Test void bosch_brake_non_bosch_steering_fail()
// BOSCH 제동장치 + MOBIS 조향장치 → FAIL
```

#### PASS 케이스 — 유효한 조합
```java
@Test void sedan_gm_mando_bosch_pass()
// Sedan + GM + MANDO + BOSCH → PASS
// CarType.SEDAN, Engine.GM, BrakeSystem.MANDO, SteeringSystem.BOSCH 커버

@Test void suv_gm_bosch_bosch_pass()
// SUV + GM + BOSCH(brake) + BOSCH(steering) → PASS
// CarType.SUV, BrakeSystem.BOSCH, SteeringSystem.BOSCH 커버

@Test void truck_gm_bosch_bosch_pass()
// Truck + GM + BOSCH(brake) + BOSCH(steering) → PASS
// CarType.TRUCK 커버

@Test void sedan_wia_continental_bosch_pass()
// Sedan + WIA + BOSCH(brake) + BOSCH(steering) → PASS (조건 1만 체크, WIA는 Sedan에 허용)
// Engine.WIA, SteeringSystem.MOBIS는 별도 처리
```

---

### AssemblyServiceTest.java

```java
@Test void assemble_returns_car()
// assemble() 호출 시 올바른 Car 객체 반환
// Car의 모든 getter 및 toString() 커버

@Test void run_broken_engine_fail()
// BROKEN 엔진 → run() → FAIL + 고장 메시지
// Engine.BROKEN 커버

@Test void run_invalid_combination_fail()
// 유효하지 않은 조합 → run() → FAIL + "자동차가 동작되지 않습니다"
// validator.validate() 실패 분기 커버

@Test void run_valid_combination_pass()
// 유효한 조합 → run() → PASS
// validator.validate() 성공 분기 커버

@Test void test_invalid_combination_fail()
// 유효하지 않은 조합 → test() → FAIL

@Test void test_valid_combination_pass()
// 유효한 조합 → test() → PASS
```

---

## enum 전체 커버 보장 계획

| enum 값 | 커버하는 테스트 |
|---------|---------------|
| `CarType.SEDAN` | sedan_continental_fail, sedan_gm_mando_bosch_pass |
| `CarType.SUV` | suv_toyota_fail, suv_gm_bosch_bosch_pass |
| `CarType.TRUCK` | truck_wia_fail, truck_mando_fail, truck_gm_bosch_bosch_pass |
| `Engine.GM` | sedan_gm_mando_bosch_pass |
| `Engine.TOYOTA` | suv_toyota_fail |
| `Engine.WIA` | truck_wia_fail |
| `Engine.BROKEN` | run_broken_engine_fail |
| `BrakeSystem.MANDO` | truck_mando_fail, sedan_gm_mando_bosch_pass |
| `BrakeSystem.CONTINENTAL` | sedan_continental_fail |
| `BrakeSystem.BOSCH` | bosch_brake_non_bosch_steering_fail, suv_gm_bosch_bosch_pass |
| `SteeringSystem.BOSCH` | suv_gm_bosch_bosch_pass |
| `SteeringSystem.MOBIS` | bosch_brake_non_bosch_steering_fail |

---

## 작업 목록

- [ ] `test/validator/ValidationResultTest.java` 생성
- [ ] `test/validator/AssemblyValidatorTest.java` 생성
- [ ] `test/service/AssemblyServiceTest.java` 생성
- [ ] `test/validator/.gitkeep` 제거
- [ ] `test/service/.gitkeep` 제거
- [ ] IntelliJ "Run with Coverage" 실행 → Line Coverage 100% 확인
- [ ] 미달 분기 발견 시 추가 테스트 작성

---

## 완료 기준
- 전체 테스트 PASS
- `src/` 기준 Line Coverage 100% (ConsoleUI 제외)
