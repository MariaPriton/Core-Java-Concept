package Transcient;

import java.io.*;

class UserSession implements Serializable {
    private String username;
    private transient String authToken; // temporary, should not be serialized
    private long loginTime;

    public UserSession(String username, String authToken, long loginTime) {
        this.username = username;
        this.authToken = authToken;
        this.loginTime = loginTime;
    }

    @Override
    public String toString() {
        return "User: " + username + ", Token: " + authToken + ", LoginTime: " + loginTime;
    }
}

public class TransientExample {
    public static void main(String[] args) {
        UserSession session = new UserSession("Alice", "XYZ123TOKEN", System.currentTimeMillis());

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("session.ser"))) {
            oos.writeObject(session);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("session.ser"))) {
            UserSession deserialized = (UserSession) ois.readObject();
            System.out.println("After deserialization: " + deserialized);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
