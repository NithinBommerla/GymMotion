import java.time.LocalDate;
import java.util.*;

public class GymMotionSystem {

    private final List<Person> members;
    private final Map<String, List<Activity>> activityHistory;

    public GymMotionSystem() {
        this.members = new ArrayList<>();
        this.activityHistory = new HashMap<>();
    }

    public static void main(String[] args) {

        GymMotionSystem system = new GymMotionSystem();
        try {
            LocalDate birthday = LocalDate.of(1990,5,15);
            Person john = new Person("John", "Doe", birthday, 75.5, 1.80, 25.0);
            system.addMember(john);

            Activity running = new Activity(ActivityType.RUNNING, LocalDate.now(), 30, 7.5,"Morning jog");
            system.addActivity("John", "Doe", running);

            System.out.println("Member Added Successfully: " +john.getName()+" "+john.getSurname());
            system.displayMemberActivities("John", "Doe");
        } catch (Exception e) {
            System.err.println("Error creating Person or Activity "+e.getMessage());
        }

    }

    public void addMember(Person person) {
        if(person == null) {
            throw new IllegalArgumentException("Person cannot be null");
        }
        members.add(person);
        activityHistory.put(person.getName()+"_"+person.getSurname(), new ArrayList<>());
    }

    public void addActivity(String name, String surname, Activity activity) {
        if(name == null || surname == null || activity == null) {
            throw new IllegalArgumentException("Person name or activity cannot be null");
        }
        List<Activity> activities = activityHistory.get(name+"_"+surname);
        if(activities == null) {
            throw new RuntimeException("Person not found with name: "+name+" surname");
        }
        activities.add(activity);
    }

    public void displayMemberActivities(String name, String surname) {
        List<Activity> activities = activityHistory.get(name+"_"+surname);
        if(activities != null) {
            System.out.println("Activities for Person "+name+" "+surname+":");
            activities.forEach(System.out::println);
        }
    }

    public Optional<Person> getMemberByName(String name, String surname) {
        return members.stream()
                .filter(person -> person.getName().equals(name) && person.getSurname().equals(surname))
                .findFirst();
    }
}
