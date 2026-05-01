package triathlon.model;

public class Race extends Entity<Integer> {
    private String name;

    public Race(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Race{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                '}';
    }
}