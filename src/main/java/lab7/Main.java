package lab7;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Hospital> hospitals = new ArrayList<>();

        hospitals.add(new Hospital(1, "Central Hospital", 350));
        hospitals.add(new Hospital(2, "City Clinic", 120));
        hospitals.add(new Hospital(3, "Regional Medical Center", 500));
        hospitals.add(new Hospital(4, "Children Hospital", 180));
        hospitals.add(new Hospital(5, "Emergency Hospital", 260));
        hospitals.add(new Hospital(6, "Small Clinic", 90));

        System.out.println("=== Початковий список ===");

        hospitals.forEach(System.out::println);

        // FILTER
        System.out.println("\n=== Фільтрація: beds > 200 ===");

        hospitals.stream()
                .filter(h -> h.getBeds() > 200)
                .forEach(System.out::println);

        // MAP
        System.out.println("\n=== Список назв лікарень ===");

        List<String> names = hospitals.stream()
                .map(Hospital::getName)
                .toList();

        names.forEach(System.out::println);

        // SORTED
        System.out.println("\n=== Сортування за beds ===");

        hospitals.stream()
                .sorted((h1, h2) ->
                        Integer.compare(h1.getBeds(), h2.getBeds()))
                .forEach(System.out::println);

        // AGGREGATION STREAM
        System.out.println("\n=== Сума beds (Stream API) ===");

        int totalBedsStream = hospitals.stream()
                .mapToInt(Hospital::getBeds)
                .sum();

        System.out.println("Сума beds = " + totalBedsStream);

        // AGGREGATION FOR
        System.out.println("\n=== Сума beds (for) ===");

        int totalBedsFor = 0;

        for (Hospital h : hospitals) {
            totalBedsFor += h.getBeds();
        }

        System.out.println("Сума beds = " + totalBedsFor);

        // LOGICAL CHECK
        System.out.println("\n=== noneMatch beds < 10 ===");

        boolean result = hospitals.stream()
                .noneMatch(h -> h.getBeds() < 10);

        System.out.println("Результат = " + result);
    }
}