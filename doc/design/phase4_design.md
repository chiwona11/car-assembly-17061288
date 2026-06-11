# Phase 4 설계 — 서비스 레이어 구현

## 목표
차량 조립과 주행/테스트 비즈니스 로직을 `src/service/` 패키지에 구현한다.
UI와 도메인 사이의 중간 레이어로, 검증은 `AssemblyValidator`에 위임한다.

---

## 생성 파일 목록

| 파일 | 종류 | 역할 |
|------|------|------|
| `src/service/AssemblyService.java` | class | 조립 / 주행 / 테스트 비즈니스 로직 |

---

## 상세 설계

### AssemblyService.java
```java
public class AssemblyService {
    private final AssemblyValidator validator;

    public AssemblyService(AssemblyValidator validator) {
        this.validator = validator;
    }

    public Car assemble(CarType carType, Engine engine,
                        BrakeSystem brakeSystem, SteeringSystem steeringSystem) {
        return new Car(carType, engine, brakeSystem, steeringSystem);
    }

    public ValidationResult run(Car car) {
        if (car.getEngine() == Engine.BROKEN)
            return ValidationResult.fail("엔진이 고장나있습니다. 자동차가 움직이지 않습니다.");

        ValidationResult result = validator.validate(car);
        if (!result.isPassed())
            return ValidationResult.fail("자동차가 동작되지 않습니다");

        return result;
    }

    public ValidationResult test(Car car) {
        return validator.validate(car);
    }
}
```

---

## 메서드별 역할 및 레거시 매핑

### assemble()
- 4개 부품을 받아 `Car` 객체를 생성해 반환
- 레거시의 `selectCarType()` / `selectEngine()` / `selectBrakeSystem()` / `selectSteeringSystem()` 에서 `stack`에 저장하던 것을 대체

### run()
- 레거시 `runProducedCar()` 대체
- 고장난 엔진 체크를 먼저 수행 (레거시 L226~230과 동일 순서)
- 이후 `validator.validate()`에 위임
- 실패 시 `"자동차가 동작되지 않습니다"` 메시지 반환 (레거시 L223과 동일)
- 성공 시 `ValidationResult.pass()` 반환 → UI에서 `car.toString()` 출력

### test()
- 레거시 `testProducedCar()` 대체
- `validator.validate()`에 전적으로 위임
- 고장난 엔진은 제한 조건에 해당하지 않으므로 별도 처리 없음

---

## 의존성 구조

```
AssemblyService
    ├── uses → Car (domain)
    ├── uses → CarType, Engine, BrakeSystem, SteeringSystem (domain)
    ├── uses → ValidationResult (validator)
    └── delegates → AssemblyValidator (validator)
```

> `AssemblyValidator`는 생성자 주입으로 받아 테스트 시 Mock 교체 가능.

---

## 레거시 매핑

| 레거시 메서드 | AssemblyService 메서드 |
|--------------|----------------------|
| `runProducedCar()` | `run(Car)` |
| `testProducedCar()` | `test(Car)` |
| `selectXxx()` + `stack` 저장 | `assemble(...)` |

---

## 작업 목록

- [ ] `src/service/AssemblyService.java` 생성
- [ ] `src/service/.gitkeep` 제거

---

## 완료 기준
- `AssemblyService`가 `AssemblyValidator`를 생성자 주입으로 받는다.
- `run()`이 고장난 엔진을 먼저 체크한 뒤 `validator`에 위임한다.
- `test()`가 `validator.validate()`에만 위임한다.
- 컴파일 오류 없음.
