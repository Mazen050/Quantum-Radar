package repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.TrafficFine;
import model.Violation;

public class FineRepository {

    private List<TrafficFine> fines = new ArrayList<>();

    public void addFine(TrafficFine fine) {
        fines.add(fine);
    }

    public List<TrafficFine> getFines() {
        return fines;
    }

    public void printAllFines() {

        for (TrafficFine fine : fines) {

            System.out.println(
                    fine.getPlateNumber()
                    + " -> "
                    + fine.getTotalAmount()
                    + " EGP");
        }
    }

    public void printViolationCounts() {

        Map<String, Integer> counts = new HashMap<>();

        for (TrafficFine fine : fines) {

            for (Violation violation : fine.getViolations()) {

                counts.put(
                        violation.getRuleName(),
                        counts.getOrDefault(
                                violation.getRuleName(),
                                0
                        ) + 1
                );
            }
        }

        counts.forEach(
                (rule, count) ->
                        System.out.println(rule + " : " + count)
        );
    }
}