# Modern Event Organizer: Records & Lambdas (JavaBasics_Task_481_V0.2)

## 📖 Description
Modern Java (17 LTS) introduces powerful features to reduce boilerplate code. This project refactors the previous event organizer by replacing the standard `Person` class with a **Record**. Additionally, the anonymous `Comparator` is replaced by a **Lambda Expression** and **Method Reference**. This combination achieves the highest level of "Clean Code" standards.

## 📋 Requirements Compliance
- **Data Records**: Used `record Person` to automatically handle constructors, getters, and `toString`.
- **Lambda Sorting**: Replaced the verbose anonymous class with a concise `(p1, p2) -> Integer.compare(...)` expression.
- **Modern Syntax**: Leveraged `Comparator.comparingInt()` for an even more declarative approach.
- **Immutability**: Records ensure that attendee data cannot be modified after creation.

## 🚀 Architectural Stack
- Java 17+ (Records, Lambda Expressions, Method References)

## 🏗️ Implementation Details
- **Person (Record)**: A compact way to declare a data carrier.
- **ModernOrganizerApp**: The refactored execution logic.

## 📋 Expected result
```text
Modern Sorted Guest List:
Hana, 19
Robin, 21
Dory, 22
Mata, 25
Sertan, 30
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_481/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── ModernOrganizerApp.java
    │                 └── event/
    │                     └── models/
    │                         └── Person.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.event.models.Person;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ModernOrganizerApp {

    public static void main(String[] args) {
        List<Person> attendees = new ArrayList<>();

        attendees.add(new Person("Robin", 21));
        attendees.add(new Person("Hana", 19));
        attendees.add(new Person("Sertan", 30));
        attendees.add(new Person("Mata", 25));
        attendees.add(new Person("Dory", 22));

        attendees.sort(Comparator.comparingInt(Person::personAge));

        System.out.println("Modern Sorted Guest List:");
        for (Person p : attendees) {
            System.out.println(p.personName() + ", " + p.personAge());
        }
    }
}
```
```java
package com.yurii.pavlenko.event.models;

public record Person(String personName, int personAge) {
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
