package main.java.com;

public class Learning {
    String pushNotification(Notification notification) {
        return switch (notification) {
            case EmailNotification emailNotification -> "Sending EMAIL to "+emailNotification.email();
            case SMSNotification smsNotification -> "Sending SMS to +"+smsNotification.phoneNumber();
            case PushNotification pushNotification -> "Sending PUSH notification to device "+pushNotification.deviceId();
        };
    }
    static void main() {
        Learning learning = new Learning();
        System.out.println(learning.pushNotification(
                new EmailNotification("abc@example.com","Test Mail")));
        System.out.println(learning.pushNotification(
                new SMSNotification("919876543210","Test Message")));
        System.out.println(learning.pushNotification(
                new PushNotification("XYZ123","Test Title")));

    }
}
