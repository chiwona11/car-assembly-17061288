import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssemblyValidatorTest {

    private AssemblyValidator validator;

    @BeforeEach
    void setUp() {
        validator = new AssemblyValidator();
    }

    // FAIL 케이스 — 제한 조건 5가지

    @Test
    void sedan_continental_fail() {
        Car car = new Car(CarType.SEDAN, Engine.GM, BrakeSystem.CONTINENTAL, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertFalse(result.isPassed());
    }

    @Test
    void suv_toyota_fail() {
        Car car = new Car(CarType.SUV, Engine.TOYOTA, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertFalse(result.isPassed());
    }

    @Test
    void truck_wia_fail() {
        Car car = new Car(CarType.TRUCK, Engine.WIA, BrakeSystem.BOSCH, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertFalse(result.isPassed());
    }

    @Test
    void truck_mando_fail() {
        Car car = new Car(CarType.TRUCK, Engine.GM, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertFalse(result.isPassed());
    }

    @Test
    void bosch_brake_non_bosch_steering_fail() {
        Car car = new Car(CarType.SEDAN, Engine.GM, BrakeSystem.BOSCH, SteeringSystem.MOBIS);
        ValidationResult result = validator.validate(car);
        assertFalse(result.isPassed());
    }

    // PASS 케이스 — 유효한 조합

    @Test
    void sedan_gm_mando_bosch_pass() {
        Car car = new Car(CarType.SEDAN, Engine.GM, BrakeSystem.MANDO, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertTrue(result.isPassed());
    }

    @Test
    void suv_gm_bosch_bosch_pass() {
        Car car = new Car(CarType.SUV, Engine.GM, BrakeSystem.BOSCH, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertTrue(result.isPassed());
    }

    @Test
    void truck_gm_bosch_bosch_pass() {
        Car car = new Car(CarType.TRUCK, Engine.GM, BrakeSystem.BOSCH, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertTrue(result.isPassed());
    }

    @Test
    void sedan_wia_bosch_bosch_pass() {
        Car car = new Car(CarType.SEDAN, Engine.WIA, BrakeSystem.BOSCH, SteeringSystem.BOSCH);
        ValidationResult result = validator.validate(car);
        assertTrue(result.isPassed());
    }
}
