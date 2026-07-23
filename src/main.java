
import java.util.List;

import model.CarInfo;
import model.CarType;
import radar.Radar;
import repository.FineRepository;
import rules.Rule;
import rules.SeatbeltRule;
import rules.SpeedRule;



public class main {

    public static void main(String[] args) {

        List<Rule> rules = List.of(
                new SpeedRule(),
                new SeatbeltRule()
        );

        FineRepository repository =
                new FineRepository();

        Radar radar =
                new Radar(rules, repository);

        radar.observe(new CarInfo(
                "ABC1234",
                "23/7/2026",
                CarType.PRIVATE,
                94,
                false));

        radar.observe(new CarInfo(
                "XYZ555",
                "23/7/2026",
                CarType.TRUCK,
                50,
                true));

        System.out.println();

        repository.printAllFines();

        System.out.println();

        repository.printViolationCounts();
    }
}