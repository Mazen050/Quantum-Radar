package radar;

import java.util.List;

import model.CarInfo;
import model.TrafficFine;
import model.Violation;
import repository.FineRepository;
import rules.Rule;

public class Radar {

    private List<Rule> rules;
    private FineRepository repository;

    public Radar(List<Rule> rules,
                 FineRepository repository) {

        this.rules = rules;
        this.repository = repository;
    }

    public void observe(CarInfo car) {

        TrafficFine fine =
                new TrafficFine(car.getPlateNumber());

        for (Rule rule : rules) {

            Violation violation = rule.check(car);

            if (violation != null)
                fine.addViolation(violation);
        }

        if (!fine.getViolations().isEmpty()) {

            repository.addFine(fine);

            fine.print();
        }
    }
}