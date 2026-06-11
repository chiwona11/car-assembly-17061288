import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssemblyServiceTest {

    private AssemblyService service;

    @BeforeEach
    void setUp() {
        service = new AssemblyService(new AssemblyValidator());
    }

    @Test
    void assemble_returns_car() {
        Car car = service.assemble(CarType.SEDAN, Engine.GM, BrakeSystem.MANDO, SteeringSystem.MOBIS);
        assertEquals(CarType.SEDAN, car.getCarType());
        assertEquals(Engine.GM, car.getEngine());
        assertEquals(BrakeSystem.MANDO, car.getBrakeSystem());
        assertEquals(SteeringSystem.MOBIS, car.getSteeringSystem());
        assertNotNull(car.toString());
    }

    @Test
    void run_broken_engine_fail() {
        Car car = service.assemble(CarType.SEDAN, Engine.BROKEN, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = service.run(car);
        assertFalse(result.isPassed());
        assertTrue(result.getMessage().contains("고장"));
    }

    @Test
    void run_invalid_combination_fail() {
        Car car = service.assemble(CarType.SEDAN, Engine.GM, BrakeSystem.CONTINENTAL, SteeringSystem.BOSCH);
        ValidationResult result = service.run(car);
        assertFalse(result.isPassed());
        assertEquals("자동차가 동작되지 않습니다", result.getMessage());
    }

    @Test
    void run_valid_combination_pass() {
        Car car = service.assemble(CarType.SEDAN, Engine.GM, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = service.run(car);
        assertTrue(result.isPassed());
    }

    @Test
    void test_invalid_combination_fail() {
        Car car = service.assemble(CarType.SUV, Engine.TOYOTA, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = service.test(car);
        assertFalse(result.isPassed());
    }

    @Test
    void test_valid_combination_pass() {
        Car car = service.assemble(CarType.TRUCK, Engine.GM, BrakeSystem.BOSCH, SteeringSystem.BOSCH);
        ValidationResult result = service.test(car);
        assertTrue(result.isPassed());
    }
}
