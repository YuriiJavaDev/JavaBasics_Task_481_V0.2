### You're an event coordinator preparing a guest list, and for some activities, you need to sort attendees by age, from youngest to oldest. Although your Person class already exists (presumably with personName and personAge fields), you need a custom, one-time sorting mechanism.

#### - First, populate a dynamic list with several Person objects, ensuring that they all have distinct personAge values. Now comes the elegant part: to sort this list of attendees by age in ascending order, you'll create a custom, unnamed Comparator. This Comparator will be declared and instantiated right where it's needed, as an anonymous class. It will specifically define how two Person objects should be compared based on their personAge. Once this comparison logic is in place, apply it to sort your list. Finally, proudly display each Person's personName and personAge on a separate line, showcasing your perfectly ordered guest list. For example, "Robin, 21."

```java

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Refactored application using modern Java features (Records and Lambdas).
 */
public class ModernOrganizerApp {

    public static void main(String[] args) {
        List<Person> attendees = new ArrayList<>();

        // Using new names as requested
        attendees.add(new Person("Robin", 21));
        attendees.add(new Person("Hana", 19));
        attendees.add(new Person("Sertan", 30));
        attendees.add(new Person("Mata", 25));
        attendees.add(new Person("Dory", 22));

        // Refactoring Step: Lambda Expression instead of Anonymous Class
        // We use the modern Comparator.comparingInt for ultimate readability

        // Display results

            // In Records, getters are called personName() instead of getPersonName()
}

/**
 * A Record is a concise way to create immutable data classes.
 * Java automatically generates the constructor, getters, equals, hashCode, and toString.
 */
```
