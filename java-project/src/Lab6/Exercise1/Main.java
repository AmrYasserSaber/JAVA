package Lab6.Exercise1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    private static final Path COUNTRIES_CSV =
            Path.of("java-project/src/Lab6/Exercise1/Countries.csv");
    private static final Path CITIES_CSV =
            Path.of("java-project/src/Lab6/Exercise1/Cities.csv");

    public static void main(String[] args) {
        try {
            List<Country> countries = loadCountries();
            List<City> cities = loadCities();

            System.out.println("=== Lab 6 - World Countries Analytics ===");

            System.out.println();
            System.out.println("1) Highest populated city of each country:");
            printHighestPopulatedCityPerCountry(countries, cities);

            System.out.println();
            System.out.println("2) Most populated country of each continent:");
            printMostPopulatedCountryPerContinent(countries);

            System.out.println();
            System.out.println("3) Highest populated capital city:");
            printHighestPopulatedCapital(countries, cities);

        } catch (IOException e) {
            System.err.println("Error reading CSV files: " + e.getMessage());
        }
    }

    private static List<Country> loadCountries() throws IOException {
        try (Stream<String> lines = Files.lines(Main.COUNTRIES_CSV)) {
            return lines
                    .filter(line -> !line.isBlank())
                    .map(Main::parseCountry)
                    .collect(Collectors.toList());
        }
    }

    private static List<City> loadCities() throws IOException {
        try (Stream<String> lines = Files.lines(Main.CITIES_CSV)) {
            return lines
                    .filter(line -> !line.isBlank())
                    .map(Main::parseCity)
                    .collect(Collectors.toList());
        }
    }

    private static Country parseCountry(String line) {
        String[] parts = line.split(",");
        if (parts.length < 6) {
            throw new IllegalArgumentException("Invalid country line: " + line);
        }

        int len = parts.length;

        String code = parts[0].trim();


        long population = Long.parseLong(parts[len - 4].trim());
        double area = Double.parseDouble(parts[len - 3].trim());
        double gnp = Double.parseDouble(parts[len - 2].trim());
        int capitalId = Integer.parseInt(parts[len - 1].trim());

        // Candidate continent is just before population
        String candidateContinent = parts[len - 5].trim();

        // Recognized continents in this dataset
        Set<String> continents = Set.of(
                "Africa",
                "Asia",
                "Europe",
                "North America",
                "South America",
                "Oceania",
                "Antarctica"
        );

        String continent;
        int nameEndIndexExclusive;

        if (continents.contains(candidateContinent)) {
            continent = candidateContinent;
            nameEndIndexExclusive = len - 5;
        } else {
            continent = "Unknown";
            nameEndIndexExclusive = len - 4;
        }

        StringBuilder nameBuilder = new StringBuilder();
        for (int i = 1; i < nameEndIndexExclusive; i++) {
            if (i > 1) {
                nameBuilder.append(", ");
            }
            nameBuilder.append(parts[i].trim());
        }
        String name = nameBuilder.toString();

        return new Country(code, name, continent, population, area, gnp, capitalId);
    }

    private static City parseCity(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid city line: " + line);
        }

        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        long population = Long.parseLong(parts[2].trim());
        String countryCode = parts[3].trim();

        return new City(id, name, population, countryCode);
    }

    private static void printHighestPopulatedCityPerCountry(List<Country> countries, List<City> cities) {
        Map<String, List<City>> citiesByCountry =
                cities.stream().collect(Collectors.groupingBy(City::getCountryCode));

        countries.stream()
                .sorted(Comparator.comparing(Country::getName))
                .forEach(country -> {
                    List<City> countryCities = citiesByCountry.get(country.getCode());
                    if (countryCities == null || countryCities.isEmpty()) {
                        return;
                    }

                    countryCities.stream()
                            .max(Comparator.comparingLong(City::getPopulation)).ifPresent(maxCity -> System.out.printf(
                                    "Country: %-40s | City: %-30s | Population: %d%n",
                                    country.getName(),
                                    maxCity.getName(),
                                    maxCity.getPopulation()
                            ));

                });
    }


    private static void printMostPopulatedCountryPerContinent(List<Country> countries) {
        Map<String, Country> mostPopulatedByContinent =
                countries.stream()
                        .filter(c -> !"Unknown".equals(c.getContinent()))
                        .collect(Collectors.groupingBy(
                                Country::getContinent,
                                Collectors.collectingAndThen(
                                        Collectors.maxBy(Comparator.comparingLong(Country::getPopulation)),
                                        opt -> opt.orElse(null)
                                )
                        ));

        mostPopulatedByContinent.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    Country c = entry.getValue();
                    System.out.printf(
                            "Continent: %-15s | Country: %-40s | Population: %d%n",
                            entry.getKey(),
                            c.getName(),
                            c.getPopulation()
                    );
                });
    }


    private static void printHighestPopulatedCapital(List<Country> countries, List<City> cities) {
        Map<Integer, City> cityById = cities.stream()
                .collect(Collectors.toMap(
                        City::getId,
                        x -> x,
                        (c1, c2) -> c1
                ));

        Optional<Map.Entry<Country, City>> maxCapitalEntry =
                countries.stream()
                        .filter(c -> c.getCapitalId() > 0)
                        .map(country -> {
                            City capital = cityById.get(country.getCapitalId());
                            return capital == null ? null : Map.entry(country, capital);
                        })
                        .filter(Objects::nonNull)
                        .max(Comparator.comparingLong(e -> e.getValue().getPopulation()));

        if (maxCapitalEntry.isPresent()) {
            Country country = maxCapitalEntry.get().getKey();
            City capital = maxCapitalEntry.get().getValue();
            System.out.printf(
                    "Highest populated capital city: %s (Country: %s, Population: %d)%n",
                    capital.getName(),
                    country.getName(),
                    capital.getPopulation()
            );
        } else {
            System.out.println("No capital cities found.");
        }
    }
}

