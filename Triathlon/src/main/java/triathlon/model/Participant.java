package triathlon.model;

public class Participant extends Entity<Integer> {
    private String name;
    public Participant(String name) {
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
        return "Participant{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                '}';
    }
}