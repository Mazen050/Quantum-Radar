package rules;

import model.CarInfo;
import model.Violation;
import model.CarType;

public class SpeedRule implements Rule {

    @Override
    public Violation check(CarInfo car) {

        int maxSpeed = switch (car.getCarType()) {
            case TRUCK -> 60;
            case PRIVATE -> 80;
            default -> Integer.MAX_VALUE;
        };

        if (car.getSpeed() > maxSpeed) {
            return new Violation(
                    "Speed Rule",
                    "Speed of " + car.getSpeed()
                            + " exceeded max allowed "
                            + maxSpeed,
                    300
            );
        }

        return null;
    }
}