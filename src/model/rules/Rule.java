package rules;

import model.CarInfo;
import model.Violation;

public interface Rule {
    Violation check(CarInfo car);
}