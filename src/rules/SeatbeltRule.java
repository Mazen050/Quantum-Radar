package rules;

import model.CarInfo;
import model.Violation;

public class SeatbeltRule implements Rule {

    @Override
    public Violation check(CarInfo car) {

        if (!car.isSeatbeltFastened()) {
            return new Violation(
                    "Seatbelt Rule",
                    "Seatbelt not fastened",
                    100
            );
        }

        return null;
    }
}