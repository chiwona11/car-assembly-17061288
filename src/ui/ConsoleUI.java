import java.util.Scanner;

public class ConsoleUI {
    private static final String CLEAR_SCREEN = "\033[H\033[2J";

    private enum Step {
        CAR_TYPE, ENGINE, BRAKE, STEERING, RUN_TEST
    }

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

    public void run() {
        Step step = Step.CAR_TYPE;

        while (true) {
            System.out.print(CLEAR_SCREEN);
            System.out.flush();

            switch (step) {
                case CAR_TYPE:  showCarTypeMenu();    break;
                case ENGINE:    showEngineMenu();     break;
                case BRAKE:     showBrakeMenu();      break;
                case STEERING:  showSteeringMenu();   break;
                case RUN_TEST:  showRunTestMenu();    break;
            }

            System.out.print("INPUT > ");
            String buf = scanner.nextLine().trim();

            if (buf.equalsIgnoreCase("exit")) {
                System.out.println("바이바이");
                break;
            }

            int answer;
            try {
                answer = Integer.parseInt(buf);
            } catch (NumberFormatException e) {
                System.out.println("ERROR :: 숫자만 입력 가능");
                delay(800);
                continue;
            }

            if (!isValidRange(step, answer)) {
                delay(800);
                continue;
            }

            if (answer == 0) {
                step = stepBack(step);
                continue;
            }

            switch (step) {
                case CAR_TYPE:
                    selectedCarType = CarType.values()[answer - 1];
                    System.out.printf("차량 타입으로 %s을 선택하셨습니다.\n", selectedCarType.getDisplayName());
                    delay(800);
                    step = Step.ENGINE;
                    break;
                case ENGINE:
                    selectedEngine = Engine.values()[answer - 1];
                    System.out.printf("%s 엔진을 선택하셨습니다.\n", selectedEngine.getDisplayName());
                    delay(800);
                    step = Step.BRAKE;
                    break;
                case BRAKE:
                    selectedBrakeSystem = BrakeSystem.values()[answer - 1];
                    System.out.printf("%s 제동장치를 선택하셨습니다.\n", selectedBrakeSystem.getDisplayName());
                    delay(800);
                    step = Step.STEERING;
                    break;
                case STEERING:
                    selectedSteeringSystem = SteeringSystem.values()[answer - 1];
                    System.out.printf("%s 조향장치를 선택하셨습니다.\n", selectedSteeringSystem.getDisplayName());
                    delay(800);
                    step = Step.RUN_TEST;
                    break;
                case RUN_TEST:
                    Car car = service.assemble(selectedCarType, selectedEngine,
                                               selectedBrakeSystem, selectedSteeringSystem);
                    if (answer == 1) {
                        ValidationResult result = service.run(car);
                        if (result.isPassed()) {
                            System.out.println(car.toString());
                            System.out.println("자동차가 동작됩니다.");
                        } else {
                            System.out.println(result.getMessage());
                        }
                        delay(2000);
                    } else if (answer == 2) {
                        System.out.println("Test...");
                        delay(1500);
                        ValidationResult result = service.test(car);
                        System.out.println(result.getMessage());
                        delay(2000);
                    }
                    break;
            }
        }
    }

    private Step stepBack(Step step) {
        switch (step) {
            case ENGINE:   return Step.CAR_TYPE;
            case BRAKE:    return Step.ENGINE;
            case STEERING: return Step.BRAKE;
            case RUN_TEST: return Step.CAR_TYPE;
            default:       return step;
        }
    }

    private boolean isValidRange(Step step, int ans) {
        switch (step) {
            case CAR_TYPE:
                if (ans < 1 || ans > 3) {
                    System.out.println("ERROR :: 차량 타입은 1 ~ 3 범위만 선택 가능");
                    return false;
                }
                break;
            case ENGINE:
                if (ans < 0 || ans > 4) {
                    System.out.println("ERROR :: 엔진은 1 ~ 4 범위만 선택 가능");
                    return false;
                }
                break;
            case BRAKE:
                if (ans < 0 || ans > 3) {
                    System.out.println("ERROR :: 제동장치는 1 ~ 3 범위만 선택 가능");
                    return false;
                }
                break;
            case STEERING:
                if (ans < 0 || ans > 2) {
                    System.out.println("ERROR :: 조향장치는 1 ~ 2 범위만 선택 가능");
                    return false;
                }
                break;
            case RUN_TEST:
                if (ans < 0 || ans > 2) {
                    System.out.println("ERROR :: Run 또는 Test 중 하나를 선택 필요");
                    return false;
                }
                break;
        }
        return true;
    }

    private void showCarTypeMenu() {
        System.out.println("        ______________");
        System.out.println("       /|            |");
        System.out.println("  ____/_|_____________|____");
        System.out.println(" |                      O  |");
        System.out.println(" '-(@)----------------(@)--'");
        System.out.println("===============================");
        System.out.println("어떤 차량 타입을 선택할까요?");
        System.out.println("1. Sedan");
        System.out.println("2. SUV");
        System.out.println("3. Truck");
        System.out.println("===============================");
    }

    private void showEngineMenu() {
        System.out.println("어떤 엔진을 탑재할까요?");
        System.out.println("0. 뒤로가기");
        System.out.println("1. GM");
        System.out.println("2. TOYOTA");
        System.out.println("3. WIA");
        System.out.println("4. 고장난 엔진");
        System.out.println("===============================");
    }

    private void showBrakeMenu() {
        System.out.println("어떤 제동장치를 선택할까요?");
        System.out.println("0. 뒤로가기");
        System.out.println("1. MANDO");
        System.out.println("2. CONTINENTAL");
        System.out.println("3. BOSCH");
        System.out.println("===============================");
    }

    private void showSteeringMenu() {
        System.out.println("어떤 조향장치를 선택할까요?");
        System.out.println("0. 뒤로가기");
        System.out.println("1. BOSCH");
        System.out.println("2. MOBIS");
        System.out.println("===============================");
    }

    private void showRunTestMenu() {
        System.out.println("멋진 차량이 완성되었습니다.");
        System.out.println("어떤 동작을 할까요?");
        System.out.println("0. 처음 화면으로 돌아가기");
        System.out.println("1. RUN");
        System.out.println("2. Test");
        System.out.println("===============================");
    }

    private void delay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }
}
