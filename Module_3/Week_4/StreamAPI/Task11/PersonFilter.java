package Module_3.Week_4.StreamAPI.Task11;
import java.util.*;
import java.util.stream.*;

public class PersonFilter {
    List<Person> filterPersons(List<Person> persons) {
        return persons.stream().filter(person -> person.getCity().equals("Almaty") && person.getAge() >= 18).collect(Collectors.toList());
    }
}
