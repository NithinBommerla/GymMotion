import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GymDatabase {
    private Map<String, Person> members;

    public GymDatabase() {
        this.members = new HashMap<>();
    }

    public void addMember(Person person) {
        String key = person.getName()+"_"+person.getSurname();
        members.put(key, person);
    }

    public Person getMember(String name, String surname) {
        String key = name+"_"+surname;
        return members.get(key);
    }

    public List<Person> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public List<Person> getMembersByActivityType(ActivityType type) {
        return members.values().stream()
                .filter(person -> !person.getActivityByType(type).isEmpty())
                .toList();
    }
}
