package Transcient;

import java.io.*;

class BankUser implements Serializable {
    private String username;
    private transient String password; // sensitive, not serialized
    private double balance;

    public BankUser(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "User: " + username + ", Password: " + password + ", Balance: " + balance;
    }
}


/*
*
* 🎯 Purpose of transient
The transient keyword tells the Java Virtual Machine (JVM) not to serialize a field when an object is written to a stream (e.g., saved to a file, sent over a network).

When the object is deserialized, the transient field will be reset to its default value (null for objects, 0 for numbers, false for booleans).

This is crucial for security, performance, and correctness.

🔑 Use Cases
Sensitive Data Protection

Passwords, PINs, or security tokens should not be stored in serialized files.

Temporary or Derived Values

Cached data or computed values that can be recalculated later.

Non-Serializable Objects

Fields like Thread, Socket, or FileInputStream cannot be serialized, so they must be marked transient.*/

public class TransientBankDemo {
    public static void main(String[] args) {
        BankUser user = new BankUser("Alice", "securePass123", 5000.0);

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("bankuser.ser"))) {
            oos.writeObject(user);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("bankuser.ser"))) {
            BankUser deserializedUser = (BankUser) ois.readObject();
            System.out.println("After deserialization: " + deserializedUser);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

