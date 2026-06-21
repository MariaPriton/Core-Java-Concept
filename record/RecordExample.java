package record;

import java.util.List;

public class RecordExample {
    public static void main(String[] args) {
        // Creating user records
        User user1 = new User(1, "Alice", "alice@example.com");
        User user2 = new User(2, "Bob", "bob@example.com");

        // Using records in a list
        List<User> users = List.of(user1, user2);

        // Printing users (toString is auto-generated)
        users.forEach(System.out::println);

        // Accessing fields
        System.out.println("User1 email: " + user1.email());
    }
}


/*
* This automatically generates:

Constructor

Getters (id(), name(), email())

toString()

equals() and hashCode()

No boilerplate code needed!*/


// Record definition
record User(int id, String name, String email) {}

