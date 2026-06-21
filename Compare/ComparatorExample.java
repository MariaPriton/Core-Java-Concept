package Compare;

import java.time.LocalDate;
import java.time.Month;
import java.util.*;

class Customer {
    int rollNo;
    String name;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    LocalDate createdDate;

    Customer(int rollNo, String name,LocalDate createdDate) {
        this.rollNo = rollNo;
        this.name = name;
        this.createdDate=createdDate;
    }

//    This is not belongs to the Comparable it is belongs to the Object
    @Override public String toString() { return rollNo + " - " + name + " - " + createdDate; }

}

public class ComparatorExample {
    public static void main(String[] args) {
            List<Customer> students = new ArrayList<>();
            students.add(new Customer(3, "Alice",LocalDate.of(2026, Month.JANUARY,01)));
            students.add(new Customer(1, "Bob",LocalDate.of(2026, Month.JANUARY,02)));
            students.add(new Customer(2, "Charlie",LocalDate.of(2026, Month.JANUARY,03)));

        Collections.sort(students, new Comparator<Customer>() {
            @Override
            public int compare(Customer s1, Customer s2) {
                return s1.name.compareTo(s2.name); // ascending by name
            }
        });


        students.stream().forEach(i->System.out.println(i));

        Collections.sort(students, new Comparator<Customer>() {
            @Override
            public int compare(Customer s1, Customer s2) {
                return s2.name.compareTo(s1.name); // descending by name
            }
        });
        students.stream().forEach(i->System.out.println(i));


        students.sort(Comparator.comparing(Customer::getRollNo));
        // Ascending by roll number
        students.sort((s1, s2) -> Integer.compare(s1.rollNo, s2.rollNo));

// Descending by roll number
        students.sort((s1, s2) -> Integer.compare(s2.rollNo, s1.rollNo));

// Ascending by name
        students.sort(Comparator.comparing(s -> s.name));

// Descending by name
        //        For string we should cast the class
        students.sort(Comparator.comparing((Customer s) -> s.name).reversed());



        students.stream()
                .sorted(Comparator.comparing(s -> s.name)) // ascending by name
                .forEach(s -> System.out.println(s.rollNo + " - " + s.name));

//        For string we should cast the class
        students.stream()
                .sorted(Comparator.comparing((Customer s) -> s.name).reversed()) // descending by name
                .forEach(s -> System.out.println(s.rollNo + " - " + s.name));


        Set<Customer> studentSet = new TreeSet<>(Comparator.comparing(Customer::getName));
        studentSet.add(new Customer(1, "Bob",LocalDate.now()));
        studentSet.add(new Customer(2, "Alice",LocalDate.now()));



        Customer[] studentArray = { new Customer(1, "Bob",LocalDate.now()), new Customer(2, "Alice",LocalDate.now()) };
        Arrays.sort(studentArray, Comparator.comparing(Customer::getName));







    }
}


