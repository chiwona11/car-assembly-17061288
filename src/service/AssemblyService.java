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
