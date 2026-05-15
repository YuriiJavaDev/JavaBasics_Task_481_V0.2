package com.yurii.pavlenko.app;

import com.yurii.pavlenko.event.models.Person;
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
        attendees.sort(Comparator.comparingInt(Person::personAge));

        // Display results
        System.out.println("Modern Sorted Guest List:");
        for (Person p : attendees) {
            // In Records, getters are called personName() instead of getPersonName()
            System.out.println(p.personName() + ", " + p.personAge());
        }
    }
}