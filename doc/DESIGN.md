# DESIGN.md — 설계 문서

## 설계 원칙
- **SRP (단일 책임 원칙)**: 각 클래스는 하나의 책임만 가짐
- **OCP (개방-폐쇄 원칙)**: 부품/타입 추가 시 기존 코드 수정 없이 enum에만 추가
- **DRY**: 검증 로직은 `AssemblyValidator` 단 한 곳에만 존재

---

## 클래스 다이어그램

```
┌─────────────┐     ┌──────────────┐     ┌─────────────────┐
│   Main.java  │────▶│  ConsoleUI   │────▶│ AssemblyService │
└─────────────┘     └──────────────┘     └─────────────────┘
                                                  │
                                    ┌─────────────┼─────────────┐
                                    ▼             ▼             ▼
                               ┌────────┐  ┌──────────┐  ┌──────────────────┐
                               │  Car   │  │Validator │  │  (domain enums)  │
                               └────────┘  └──────────┘  └──────────────────┘
                                    │
                    ┌───────────────┼───────────────┐
                    ▼               ▼               ▼               ▼
              ┌─────────┐  ┌──────────────┐  ┌────────────┐ ┌───────────────┐
              │ CarType │  │    Engine    │  │BrakeSystem │ │SteeringSystem │
              │  enum   │  │    enum      │  │   enum     │ │    enum       │
              └─────────┘  └──────────────┘  └────────────┘ └───────────────┘
```

---

## 클래스별 설계 상세

### domain/CarType.java
```java
public enum CarType {
    SEDAN("Sedan"),
    SUV("SUV"),
    TRUCK("Truck");

    private final String displayName;
    // getter
}
```

### domain/Engine.java
```java
public enum Engine {
    GM("GM"),
    TOYOTA("TOYOTA"),
    WIA("WIA"),
    BROKEN("고장난 엔진");

    private final String displayName;
    // getter
}
```

### domain/BrakeSystem.java
```java
public enum BrakeSystem {
    MANDO("MANDO"),
    CONTINENTAL("CONTINENTAL"),
    BOSCH("BOSCH");

    private final String displayName;
    // getter
}
```

### domain/SteeringSystem.java
```java
public enum SteeringSystem {
    BOSCH("BOSCH"),
    MOBIS("MOBIS");

    private final String displayName;
    // getter
}
```
> **Note**: 레거시에서 `BOSCH_B`(제동장치)와 `BOSCH_S`(조향장치)로 구분했던 문제를
> 각 enum이 자신의 카테고리를 가지므로 이름 충돌 없이 해결됨.

### domain/Car.java
```java
public class Car {
    private final CarType carType;
    private final Engine engine;
    private final BrakeSystem brakeSystem;
    private final SteeringSystem steeringSystem;

    // 생성자, getter
    // toString() — 부품 조합 출력용
}
```

### validator/AssemblyValidator.java
```java
public class AssemblyValidator {

    public ValidationResult validate(Car car) {
        // 제한 조건 5가지 순서대로 검사
        // 실패 시 즉시 ValidationResult.fail(msg) 반환
        // 모두 통과 시 ValidationResult.pass() 반환
    }
}
```

**ValidationResult (inner class 또는 별도 클래스)**
```java
public class ValidationResult {
    private final boolean passed;
    private final String message;

    public static ValidationResult pass() { ... }
    public static ValidationResult fail(String message) { ... }
}
```

### service/AssemblyService.java
```java
public class AssemblyService {
    private final AssemblyValidator validator;

    public Car assemble(CarType carType, Engine engine,
                        BrakeSystem brakeSystem, SteeringSystem steeringSystem) {
        return new Car(carType, engine, brakeSystem, steeringSystem);
    }

    public ValidationResult run(Car car) {
        if (car.getEngine() == Engine.BROKEN) {
            return ValidationResult.fail("엔진이 고장나있습니다. 자동차가 움직이지 않습니다.");
        }
        return validator.validate(car);
    }

    public ValidationResult test(Car car) {
        return validator.validate(car);
    }
}
```

### ui/ConsoleUI.java
```java
public class ConsoleUI {
    private final AssemblyService service;
    private final Scanner scanner;

    public void run() {
        // 레거시의 step 기반 while 루프 유지
        // UI 출력과 입력 처리만 담당
        // 비즈니스 로직은 service에 위임
    }
}
```

---

## 레거시 → 리팩토링 매핑

| 레거시 | 리팩토링 |
|--------|----------|
| `stack[0]` (CarType) | `Car.carType` (CarType enum) |
| `stack[1]` (Engine) | `Car.engine` (Engine enum) |
| `stack[2]` (BrakeSystem) | `Car.brakeSystem` (BrakeSystem enum) |
| `stack[3]` (SteeringSystem) | `Car.steeringSystem` (SteeringSystem enum) |
| `isValidCheck()` | `AssemblyValidator.validate()` |
| `testProducedCar()` | `AssemblyService.test()` → `validator.validate()` |
| `runProducedCar()` | `AssemblyService.run()` |
| `showXxxMenu()` | `ConsoleUI` 내 메서드들 |
| `BOSCH_B`, `BOSCH_S` | `BrakeSystem.BOSCH`, `SteeringSystem.BOSCH` (충돌 없음) |

---

## 테스트 전략

### AssemblyValidatorTest — 제한 조건 검증
| 테스트 케이스 | 기댓값 |
|--------------|-------|
| Sedan + Continental 제동장치 | FAIL |
| SUV + TOYOTA 엔진 | FAIL |
| Truck + WIA 엔진 | FAIL |
| Truck + Mando 제동장치 | FAIL |
| Bosch 제동장치 + Mobis 조향장치 | FAIL |
| Sedan + GM + Mando + Bosch | PASS |
| SUV + GM + Bosch + Bosch | PASS |
| Truck + GM + Bosch + Bosch | PASS |

### AssemblyServiceTest — 서비스 레이어
| 테스트 케이스 | 기댓값 |
|--------------|-------|
| 고장난 엔진으로 run() | FAIL (고장 메시지) |
| 유효한 조합으로 run() | PASS |
| 유효하지 않은 조합으로 test() | FAIL |
