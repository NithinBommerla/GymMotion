import java.time.LocalDate;
import java.util.List;

public class Activity {
    private ActivityType type;
    private LocalDate date;
    private int duration;
    private double intensity;
    private String notes;

    public Activity(ActivityType type, LocalDate date, int duration, double intensity, String notes) {
        this.type = type;
        this.date = date;
        this.duration = validatePositiveInt(duration, "Duration");
        this.intensity = validateRange(intensity, 1, 10, "Intensity");
        this.notes = notes != null ? notes : "";
    }

    private int validatePositiveInt(int value, String fieldName) {
        if(value <= 0) {
            throw new IllegalArgumentException(fieldName+" must be positive");
        }
        return value;
    }

    private double validateRange(double value, double min, double max, String fieldName) {
        if(value < min || value > max) {
            throw new IllegalArgumentException(fieldName+" must be between "+min+" and "+max);
        }
        return value;
    }

    public ActivityType getType() {
        return type;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getDuration() {
        return duration;
    }

    public double getIntensity() {
        return intensity;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        return "Activity{" +
                "type=" + type +
                ", date=" + date +
                ", duration=" + duration +
                ", intensity=" + intensity +
                ", notes='" + notes + '\'' +
                '}';
    }
}
