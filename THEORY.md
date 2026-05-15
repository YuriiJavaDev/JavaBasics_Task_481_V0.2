## Comparator Interface: Creation, Use.

### 1. Introduction

In life, a single way to compare objects is rarely enough. Imagine you have a list of users: sometimes you want to sort them by first name, sometimes by age, and sometimes by last name length. Or you have a class that you don't even author, and adding compareTo to it won't work. For these kinds of cases, Java has the Comparator interface.

**When Comparable is Not Enough**

- **The class cannot be modified** (for example, it's from a third-party library).
- **You need multiple sorting methods** (by different fields).
- **You want to separate the comparison logic from the class itself** (for example, to sort differently in different parts of the program).

**Analogy**

If Comparable is the built-in "natural ordering" of an object, then Comparator is an external judge that can evaluate your objects by any criteria: today by name, tomorrow by age, the day after tomorrow by name length.

### 2. The Comparator Interface: Syntax and Contract

#### Interface Declaration

```java
public interface Comparator<T> {
    int compare(T o1, T o2);
}
```

**The compare method must return:**

- A negative number if the first object is "less than" the second.
- 0 if they are equal.
- A positive number if the first is "greater than" the second.

The contract is the same as for Comparable, except now two objects are compared, not "current" and "other" via compareTo.

#### Example: Comparator for sorting by last name

Let's say we have a Person class:

```java
public class Person {
    private String firstName;
    private String lastName;
    private int age;
    
    // Constructor and getters 
    public Person(String firstName, String lastName, int age) { 
        this.firstName = firstName; 
        this.lastName = lastName; 
        this.age = age; 
    } 
    public String getFirstName() {
        return firstName;
    } 
    public String getLastName() {
        return lastName;
    } 
    public int getAge() {
        return age;
    }
}
```

Let's create a comparator that will sort by last name:

```java
import java.util.Comparator;

public class LastNameComparator implements Comparator<Person> { 
    @Override 
    public int compare(Person a, Person b) { 
        return a.getLastName().compareTo(b.getLastName()); 
    }
}
```

**Note:** The compareTo method on Strings compares them in alphabetical order.

### 3. Using Comparator: Sorting Collections

#### Sorting with a Comparator

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Anna", "Kostetskaya", 25));
        people.add(new Person("Boris", "Novak", 20));
        people.add(new Person("Victoria", "Bell", 22));
        
        // Sort by last name
        Collections.sort(people, new LastNameComparator());
        
        for (Person p : people) {
            System.out.println(p.getLastName() + " " + p.getFirstName());
        }
    }
}
```

**Result:**

```
Bell Victoria
Kostetskaya Anna
Novak Boris
```

#### Sorting by age using a comparator

Even if a class already implements Comparable by name, you can create a separate comparator by age:

```java
public class AgeComparator implements Comparator<Person> {
    @Override
    public int compare(Person a, Person b) {
        return Integer.compare(a.getAge(), b.getAge());
    }
}
```

And use similarly:

```java
Collections.sort(people, new AgeComparator());
```

**Result:**

```
Boris Novak (20)
Victoria Bell (22)
Anna Kostetskaya (25)
```

#### Example: Selecting a comparator on the fly

```java
Collections.sort(people, new LastNameComparator()); // By last name
Collections.sort(people, new AgeComparator()); // By age
```

### 4. Anonymous Classes and Lambda Expressions

Comparators can be created on the fly without declaring separate classes.

#### Anonymous Class

```java
Collections.sort(people, new Comparator<Person>() {
    @Override
    public int compare(Person a, Person b) {
        return a.getFirstName().compareTo(b.getFirstName());
    }
});
```

#### Lambda Expression

```java
Collections.sort(people, (a, b) -> a.getFirstName().compareTo(b.getFirstName()));
```

Or even shorter, with the List.sort list method:

```java
people.sort((a, b) -> a.getFirstName().compareTo(b.getFirstName()));
```

- Anonymous classes are the old, cumbersome way.
- Lambda is modern and compact.

### 5. Examples: sorting by different criteria

#### Sorting by last name length

```java
Comparator<Person> byLastNameLength = (a, b) -> Integer.compare(a.getLastName().length(), b.getLastName().length());
people.sort(byLastNameLength);
```

#### Sorting by age, then by name (multi-level)

```java
Comparator<Person> byAgeThenName = (a, b) -> {
    int cmp = Integer.compare(a.getAge(), b.getAge());
    if (cmp != 0) return cmp;
    return a.getFirstName().compareTo(b.getFirstName());
};
people.sort(byAgeThenName);
```

#### Using a comparator for searching (example)

The comparator is applicable not only to sorting, but also to searching in sorted collections:

```java
    // people should be sorted by age!
    Person key = new Person("?", "?", 22);
    int idx = Collections.binarySearch(people, key, new AgeComparator());
    if (idx >= 0) {
        System.out.println("Found a person with age 22: " + people.get(idx));
    }
```

### 6. Best Practices and Peculiarities of Working with Comparators

#### Don't Break the Contract

- If compare(a, b) returns 0, then compare(b, a) should also return 0.
- If compare(a, b) > 0, then compare(b, a) < 0.
- Consider possible null values (see below).

#### Don't Forget About equals and hashCode

Although comparators compare objects "in their own way," for structures like TreeSet or when searching for keys in TreeMap, it's important that the comparator's comparison logic be consistent with equals. Otherwise, you may get unexpected results: two different objects are considered equal by the comparator, but not equal by equals.

#### Sorting with nulls

If fields can be null, use the "ready-made" helpers:

```java
Comparator<Person> byLastNameNullSafe = Comparator.comparing(Person::getLastName, Comparator.nullsLast(String::compareTo));
people.sort(byLastNameNullSafe);
```

### 7. Useful nuances

#### Table: Comparing Comparable and Comparator

| | **Comparable** | **Comparator** |
| --- | --- | --- |
| Where is it implemented? | In the class itself | In a separate class/lambda |
| Method | `int compareTo(T o)` | `int compare(T o1, T o2)` |
| How many variants? | Only one "natural" one | As many as you like, for any needs |
| Usage | `Collections.sort(list)` | `Collections.sort(list, comp)` |
| Can I use other classes? | No | Yes |

#### Example: descending sort

You can reverse the order manually:

```java
Comparator<Person> byAgeDesc = (a, b) -> Integer.compare(b.getAge(), a.getAge());
people.sort(byAgeDesc);
```

Or using reversed():

```java
Comparator<Person> byAge = Comparator.comparingInt(Person::getAge);
people.sort(byAge.reversed());
```

### 8. Common Mistakes When Working with Comparator

**Error №1: Violating the Comparator Contract.** If you forget that compare(a, b) and compare(b, a) must be opposite in sign, or return arbitrary values ​​(for example, just the difference—a.getAge() - b.getAge(), which can overflow), the result will be unpredictable. Use Integer.compare instead of subtraction—it's safer.

**Error №2: Ignoring Null Values.** If the fields you're comparing can be null, be sure to handle this case (e.g., using Comparator.nullsFirst/Comparator.nullsLast). Otherwise, you can easily get a NullPointerException at the most unexpected moment.

**Error №3: Inconsistent sorting criteria.** If a comparator returns different values ​​for the same objects (for example, if it uses a random number or a highly volatile field), sorting may behave erratically.

**Error №4: Inconsistency with equals.** If compare(a, b) == 0, but a.equals(b) is false, collections like TreeSet and TreeMap may not work as expected. Ideally, equality by comparator and equals should match.

**Error №5: Sorting without a comparator for foreign classes.** If you try to sort objects of a "foreign" class without Comparable and without passing a Comparator, you'll get a compile-time error. Pass an explicit comparator.
