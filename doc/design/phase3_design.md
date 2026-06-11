# Phase 3 설계 — 검증 로직 구현

## 목표
레거시의 `isValidCheck()`와 `testProducedCar()`에 중복 존재하던 제한 조건 검증 로직을
`src/validator/` 패키지에 단일화한다.

---

## 생성 파일 목록

| 파일 | 종류 | 역할 |
|------|------|------|
| `src/validator/ValidationResult.java` | class | 검증 결과 (passed, message) |
| `src/validator/AssemblyValidator.java` | class | 5가지 제한 조건 검사 |

---

## 상세 설계

### ValidationResult.java
```java
public class ValidationResult {
    private final boolean passed;
    private final String message;

    private ValidationResult(boolean passed, String message) {
        this.passed = passed;
        this.message = message;
    }

    public static ValidationResult pass() {
        return new ValidationResult(true, "자동차 부품 조합 테스트 결과 : PASS");
    }

    public static ValidationResult fail(String message) {
        return new ValidationResult(false, message);
    }

    public boolean isPassed() { return passed; }
    public String getMessage() { return message; }
}
```
> 생성자를 `private`으로 막고 정적 팩토리 메서드(`pass()`, `fail()`)만 노출.
> 호출부에서 `new`를 쓰지 않아 의도가 명확해짐.

### AssemblyValidator.java
```java
public class AssemblyValidator {

    public ValidationResult validate(Car car) {
        if (car.getCarType() == CarType.SEDAN
                && car.getBrakeSystem() == BrakeSystem.CONTINENTAL)
            return ValidationResult.fail("Sedan에는 Continental 제동장치 사용 불가");

        if (car.getCarType() == CarType.SUV
                && car.getEngine() == Engine.TOYOTA)
            return ValidationResult.fail("SUV에는 TOYOTA 엔진 사용 불가");

        if (car.getCarType() == CarType.TRUCK
                && car.getEngine() == Engine.WIA)
            return ValidationResult.fail("Truck에는 WIA 엔진 사용 불가");

        if (car.getCarType() == CarType.TRUCK
                && car.getBrakeSystem() == BrakeSystem.MANDO)
            return ValidationResult.fail("Truck에는 Mando 제동장치 사용 불가");

        if (car.getBrakeSystem() == BrakeSystem.BOSCH
                && car.getSteeringSystem() != SteeringSystem.BOSCH)
            return ValidationResult.fail("Bosch 제동장치에는 Bosch 조향장치 이외 사용 불가");

        return ValidationResult.pass();
    }
}
```

---

## 제한 조건 매핑

| # | 제한 조건 | 레거시 위치 |
|---|-----------|------------|
| 1 | Sedan + Continental → 불가 | `isValidCheck()` L213, `testProducedCar()` L245 |
| 2 | SUV + TOYOTA 엔진 → 불가 | `isValidCheck()` L214, `testProducedCar()` L247 |
| 3 | Truck + WIA 엔진 → 불가 | `isValidCheck()` L215, `testProducedCar()` L249 |
| 4 | Truck + Mando 제동장치 → 불가 | `isValidCheck()` L216, `testProducedCar()` L251 |
| 5 | Bosch 제동장치 + 비Bosch 조향장치 → 불가 | `isValidCheck()` L217, `testProducedCar()` L253 |

> 레거시에서 두 곳에 나뉘어 있던 로직이 `AssemblyValidator.validate()` 하나로 통합됨.

---

## 작업 목록

- [ ] `src/validator/ValidationResult.java` 생성
- [ ] `src/validator/AssemblyValidator.java` 생성
- [ ] `src/validator/.gitkeep` 제거

---

## 완료 기준
- 제한 조건 5가지가 `AssemblyValidator.validate()` 한 곳에만 존재한다.
- `ValidationResult`는 `pass()` / `fail(message)` 정적 팩토리로만 생성된다.
- 컴파일 오류 없음.
