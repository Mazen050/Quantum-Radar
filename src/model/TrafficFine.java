package model;

import java.util.ArrayList;
import java.util.List;

public class TrafficFine {

    private String plateNumber;
    private final List<Violation> violations = new ArrayList<>();

    public TrafficFine(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public void addViolation(Violation violation) {
        violations.add(violation);
    }

    public int getTotalAmount() {
        return violations.stream()
                .mapToInt(Violation::getFee)
                .sum();
    }

    public void print() {

        System.out.println("Traffic fine for car " + plateNumber);

        System.out.println("Total amount: "
                + getTotalAmount()
                + " EGP");

        System.out.println("Violations:");

        for (Violation v : violations) {
            System.out.println("- "
                    + v.getDescription()
                    + " : "
                    + v.getFee()
                    + " EGP");
        }
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public String getPlateNumber() {
        return plateNumber;
    }
}