package Compare;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {
    int rollNo;
    String name;
    LocalDate createdDate;

    Student(int rollNo, String name,LocalDate createdDate) {
        this.rollNo = rollNo;
        this.name = name;
        this.createdDate=createdDate;
    }

    // Natural ordering: by roll number
//    This is for ASC
    /*@Override
    public int compareTo(Student other) {
        return this.rollNo - other.rollNo;
    }*/

    //    This is for DESC
    /*@Override
    public int compareTo(Student other) {
        return other.rollNo-this.rollNo;
    }*/


//    Here the compare value should be in return the Integer
//    Name ASC Based on the Length
    /* @Override
    public int compareTo(Student other) {
        return this.name.length()-other.name.length();
    }*/

    //    Name DESC Based on the Length

  /*  @Override
    public int compareTo(Student other) {
        return other.name.length() - this.name.length();
    }*/



//    Date Based DESC
   /* @Override
    public int compareTo(Student other) {
        return other.createdDate.compareTo(this.createdDate);
    }*/


    //    Date Based ASC
    @Override
    public int compareTo(Student other) {
        return this.createdDate.compareTo(other.createdDate);
    }

//    This is not belongs to the Comparable it is belongs to the Object
    @Override public String toString() { return rollNo + " - " + name + " - " + createdDate; }

}

public class ComparableExample {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(3, "Alice",LocalDate.of(2026, Month.JANUARY,01)));
        students.add(new Student(1, "Bob",LocalDate.of(2026, Month.JANUARY,02)));
        students.add(new Student(2, "Charlie",LocalDate.of(2026, Month.JANUARY,03)));

        students.sort((Student e1,Student e2)->e2.createdDate.compareTo(e1.createdDate));
        students.sort(Comparator.comparingInt(i->i.rollNo));

        Collections.sort(students); // Uses compareTo()

        for (Student s : students) {
            System.out.println(s.rollNo + " - " + s.name + " - " +s.createdDate);
        }

        Comparator<Student> compareByRollDesc = (e1,e2)-> Integer.compare(e1.rollNo, e2.rollNo);
        students.sort(compareByRollDesc);
    }
}



/*
* Comparable in Java – Summary
Purpose:
Comparable<T> is used to define the natural ordering of objects of a class. It allows objects to be sorted using Collections.sort() or Arrays.sort() without needing an external comparator.

Key Method:

java
public int compareTo(T other)
Returns a negative integer → this < other

Returns zero → this == other

Returns a positive integer → this > other

Your Implementations Covered:

Roll number

Ascending: this.rollNo - other.rollNo

Descending: other.rollNo - this.rollNo

Name length

Ascending: this.name.length() - other.name.length()

Descending: other.name.length() - this.name.length()

Created date

Ascending: this.createdDate.compareTo(other.createdDate)

Descending: other.createdDate.compareTo(this.createdDate)

Other Useful Variations:

Lexicographic ordering by name (this.name.compareTo(other.name))

Case-insensitive ordering (this.name.compareToIgnoreCase(other.name))

Multi-field comparison (tie-breakers: date → name → rollNo)

Limitations:

A class can only have one natural ordering via Comparable.

If multiple sorting strategies are needed, use Comparator instead.

toString():

Not part of Comparable.

Used only for readable string representation when printing objects.

Final Takeaway
With Comparable, you’ve defined how Student objects should be ordered naturally. You’ve already explored roll numbers, names, and dates. The only “pending” aspect is multi-field comparison (tie-breakers) and lexicographic name ordering, which are common in production systems. For flexible, runtime sorting, you’d switch to Comparator.
*
*
* */

