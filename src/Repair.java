import java.time.LocalDateTime;

public class Repair {
    private int id;
    private String model;
    private double cost;
    private LocalDateTime start;
    private LocalDateTime end;

    public Repair(int id, String model, double cost, LocalDateTime start, LocalDateTime end) {
        this.id = id;
        this.model = model;
        this.cost = cost;
        this.start = start;
        this.end = end;
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public double getCost() { return cost; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }

    // Длительность ремонта в часах (для java.time задания)
    public long getDurationHours() {
        return java.time.Duration.between(start, end).toHours();
    }

    @Override
    public String toString() {
        return "Repair{id=" + id + ", model='" + model + "', cost=" + cost +
                ", duration=" + getDurationHours() + "h}";
    }
}