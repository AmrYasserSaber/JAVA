package Lab6.Exercise1;

public class Country {

    private final String code;
    private final String name;
    private final String continent;
    private final long population;
    private final double area;
    private final double gnp;
    private final int capitalId;

    public Country(String code,
                   String name,
                   String continent,
                   long population,
                   double area,
                   double gnp,
                   int capitalId) {
        this.code = code;
        this.name = name;
        this.continent = continent;
        this.population = population;
        this.area = area;
        this.gnp = gnp;
        this.capitalId = capitalId;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContinent() {
        return continent;
    }

    public long getPopulation() {
        return population;
    }

    public int getCapitalId() {
        return capitalId;
    }

    @Override
    public String toString() {
        return "Country{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", continent='" + continent + '\'' +
                ", population=" + population +
                ", area=" + area +
                ", gnp=" + gnp +
                ", capitalId=" + capitalId +
                '}';
    }
}

