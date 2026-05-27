package lab7;

public class Hospital {

    private int id;
    private String name;
    private int beds;

    public Hospital(int id, String name, int beds) {
        this.id = id;
        this.name = name;
        this.beds = beds;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBeds() {
        return beds;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", beds=" + beds +
                '}';
    }
}
