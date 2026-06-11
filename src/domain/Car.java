public class Car {
    private final CarType carType;
    private final Engine engine;
    private final BrakeSystem brakeSystem;
    private final SteeringSystem steeringSystem;

    public Car(CarType carType, Engine engine,
               BrakeSystem brakeSystem, SteeringSystem steeringSystem) {
        this.carType = carType;
        this.engine = engine;
        this.brakeSystem = brakeSystem;
        this.steeringSystem = steeringSystem;
    }

    public CarType getCarType()               { return carType; }
    public Engine getEngine()                 { return engine; }
    public BrakeSystem getBrakeSystem()       { return brakeSystem; }
    public SteeringSystem getSteeringSystem() { return steeringSystem; }

    @Override
    public String toString() {
        return String.format(
            "Car Type : %s\nEngine   : %s\nBrake    : %s\nSteering : %s",
            carType.getDisplayName(),
            engine.getDisplayName(),
            brakeSystem.getDisplayName(),
            steeringSystem.getDisplayName()
        );
    }
}
