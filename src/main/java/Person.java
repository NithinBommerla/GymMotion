import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Person {
    private String name;
    private String surname;
    private LocalDate birthday;
    private double weight;
    private double height;
    private double muscleMassIndex;
    private List<Activity> activities;
    private List<FitnessMetric> metrics;

    public Person(String name, String surname, LocalDate birthday, double weight, double height, double muscleMassIndex) {
        this.name = validateString(name, "Name");
        this.surname = validateString(surname, "Surname");
        this.birthday = birthday;
        this.weight = validatePositive(weight, "Weight");
        this.height = validatePositive(height, "Height");
        this.muscleMassIndex = validatePositive(muscleMassIndex, "MuscleMassIndex");

        this.activities = new ArrayList<>();
        this.metrics = new ArrayList<>();
    }

    private String validateString(String value, String fieldName) {
        if(value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName+" cannot be null");
        }
        return value.trim();
    }

    private double validatePositive(double value, String fieldName) {
        if(value <= 0) {
            throw new IllegalArgumentException(fieldName+" must be positive");
        }
        return value;
    }

    public void addActivity(Activity activity) {
        if(activity != null) {
            activities.add(activity);
        }
    }

    public void addMetric(FitnessMetric metric) {
        if(metric != null) {
            metrics.add(metric);
        }
    }

    public List<Activity> getActivityByType(ActivityType type) {
        return activities.stream()
                .filter(activity -> activity.getType() == type)
                .toList();
    }

    public double calculateBMI() {
        return weight / (height * height);
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public double getMuscleMassIndex() {
        return muscleMassIndex;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public List<FitnessMetric> getMetrics() {
        return metrics;
    }
}





















