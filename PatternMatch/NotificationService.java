package PatternMatch;

// Define a sealed interface for different notification types
sealed interface Notification permits EmailNotification, SMSNotification, PushNotification {}

record EmailNotification(String subject, String body, String recipient) implements Notification {}
record SMSNotification(String phoneNumber, String message) implements Notification {}
record PushNotification(String deviceId, String title, String content) implements Notification {}

public class NotificationService {

    public static void sendNotification(Notification notification) {
        switch (notification) {
            case EmailNotification email -> {
                System.out.println("Sending Email to " + email.recipient());
                System.out.println("Subject: " + email.subject());
                System.out.println("Body: " + email.body());
            }
            case SMSNotification sms -> {
                System.out.println("Sending SMS to " + sms.phoneNumber());
                System.out.println("Message: " + sms.message());
            }
            case PushNotification push -> {
                System.out.println("Sending Push Notification to device " + push.deviceId());
                System.out.println("Title: " + push.title());
                System.out.println("Content: " + push.content());
            }
        }
    }

    public static void main(String[] args) {
        Notification n1 = new EmailNotification("Welcome!", "Thanks for signing up.", "alice@example.com");
        Notification n2 = new SMSNotification("+1234567890", "Your OTP is 4321");
        Notification n3 = new PushNotification("device-001", "Update Available", "Install the latest version now!");

        sendNotification(n1);
        sendNotification(n2);
        sendNotification(n3);
    }
}

