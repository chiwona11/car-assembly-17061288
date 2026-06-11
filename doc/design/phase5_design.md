# Phase 5 설계 — UI 레이어 구현

## 목표
콘솔 입출력과 step 기반 흐름 제어를 `src/ui/ConsoleUI.java`에 구현한다.
비즈니스 로직은 `AssemblyService`에 위임하고, UI는 출력과 입력만 담당한다.

---

## 생성 파일 목록

| 파일 | 종류 | 역할 |
|------|------|------|
| `src/ui/ConsoleUI.java` | class | 메뉴 출력, 입력 수신, step 흐름 관리 |

---

## 상세 설계

### ConsoleUI.java
```java
public class ConsoleUI {
    private static final String CLEAR_SCREEN = "\033[H\033[2J";

    private final AssemblyService service;
    private final Scanner scanner;

    private CarType selectedCarType;
    private Engine selectedEngine;
    private BrakeSystem selectedBrakeSystem;
    private SteeringSystem selectedSteeringSystem;

    public ConsoleUI(AssemblyService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void run() { ... }

    private void showCarTypeMenu() { ... }
    private void showEngineMenu() { ... }
    private void showBrakeMenu() { ... }
    private void showSteeringMenu() { ... }
    private void showRunTestMenu() { ... }
    private int readInput(int min, int max, String errorMsg) { ... }
    private void delay(int ms) { ... }
}
```

---

## Step 흐름 설계

```
[CAR_TYPE] → [ENGINE] → [BRAKE] → [STEERING] → [RUN_TEST]
     ↑           ↑          ↑           ↑
     └───────────┴──────────┴───────────┘  (0: 뒤로가기)
```

레거시의 `int step` + `switch` 구조를 유지하되, enum으로 단계를 표현한다.

```java
private enum Step {
    CAR_TYPE, ENGINE, BRAKE, STEERING, RUN_TEST
}
```

---

## 메서드별 역할

### run()
- `while(true)` 루프로 step 기반 흐름 제어
- 각 step에서 메뉴 출력 → 입력 수신 → 선택 저장 → 다음 step 이동
- `exit` 입력 시 루프 종료

### showXxxMenu()
- 레거시의 `showXxxMenu()` 메서드와 동일한 출력
- 단순 출력만 담당

### readInput(min, max, errorMsg)
- 숫자 외 입력 시 에러 메시지 출력 후 재입력 요청
- 범위 벗어난 입력 시 에러 메시지 출력 후 재입력 요청
- 레거시의 `isValidRange()` 로직을 흡수

### RUN_TEST step 처리
```
1 선택 (RUN)  → service.run(car) → result 출력
2 선택 (TEST) → service.test(car) → result 출력
0 선택        → CAR_TYPE step으로 초기화
```

---

## 레거시 매핑

| 레거시 | ConsoleUI |
|--------|-----------|
| `int step` + 상수 | `Step` enum |
| `int[] stack` | 인스턴스 필드 (`selectedXxx`) |
| `showXxxMenu()` | 동일 메서드명 유지 |
| `isValidRange()` | `readInput()` 내부로 흡수 |
| `selectXxx()` | `selectedXxx` 필드에 직접 저장 |
| `runProducedCar()` | `service.run(car)` 위임 |
| `testProducedCar()` | `service.test(car)` 위임 |

---

## 작업 목록

- [ ] `src/ui/ConsoleUI.java` 생성
- [ ] `src/ui/.gitkeep` 제거

---

## 완료 기준
- 레거시와 동일한 UX (메뉴 출력 텍스트, 에러 메시지, 흐름) 유지
- 비즈니스 로직이 `ConsoleUI` 내에 없고 `AssemblyService`에 위임
- `Step` enum으로 단계 표현 (매직넘버 없음)
- 컴파일 오류 없음
