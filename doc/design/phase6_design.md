# Phase 6 설계 — 진입점 구현

## 목표
`Main.java`에서 의존성을 조립하고 `ConsoleUI`를 실행한다.
객체 생성과 의존성 연결만 담당하며 비즈니스 로직은 없다.

---

## 생성 파일 목록

| 파일 | 종류 | 역할 |
|------|------|------|
| `src/Main.java` | class | 의존성 조립 및 애플리케이션 진입점 |

---

## 상세 설계

### Main.java
```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AssemblyValidator validator = new AssemblyValidator();
        AssemblyService service = new AssemblyService(validator);
        Scanner scanner = new Scanner(System.in);

        new ConsoleUI(service, scanner).run();

        scanner.close();
    }
}
```

---

## 의존성 조립 구조

```
Main
 ├── new AssemblyValidator()
 ├── new AssemblyService(validator)
 ├── new Scanner(System.in)
 └── new ConsoleUI(service, scanner).run()
```

---

## 작업 목록

- [ ] `src/Main.java` 생성

---

## 완료 기준
- `Main.java`가 의존성 조립 외 다른 로직을 포함하지 않는다.
- 컴파일 및 실행 오류 없음.
