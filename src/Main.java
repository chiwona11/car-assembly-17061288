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
