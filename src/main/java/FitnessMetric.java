import java.time.LocalDate;

public class FitnessMetric {
    private LocalDate date;
    private double weight;
    private double muscleMass;
    private double bodyFatPercentage;

    public FitnessMetric(LocalDate date, double weight, double muscleMass, double bodyFatPercentage) {
        this.date = date;
        this.weight = weight;
        this.muscleMass = muscleMass;
        this.bodyFatPercentage = bodyFatPercentage;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getWeight() {
        return weight;
    }

    public double getMuscleMass() {
        return muscleMass;
    }

    public double getBodyFatPercentage() {
        return bodyFatPercentage;
    }
}
