package com.learning.modernjava;

import com.learning.modernjava.utils.Priority;

public class Learning {
    String processNotification(Notification notification) {
        return switch (notification) {
            case EmailNotification emailNotification -> "Sending EMAIL to "+emailNotification.email();
            case SMSNotification smsNotification -> "Sending SMS to +"+smsNotification.phoneNumber();
            case PushNotification pushNotification -> "Sending PUSH notification to device "+pushNotification.deviceId();
        };
    }

    Priority getPriority(int value){
         return switch (value) {
            case 1-> Priority.LOW;
            case 2->Priority.MEDIUM;
            case 3->Priority.HIGH;
            default->throw new IllegalArgumentException("Invalid Priority: " + value);
        };
    }

    static void main() {
        Learning learning = new Learning();
        System.out.println(learning.processNotification(
                new EmailNotification("abc@example.com","Test Mail")));
        System.out.println(learning.processNotification(
                new SMSNotification("919876543210","Test Message")));
        System.out.println(learning.processNotification(
                new PushNotification("XYZ123","Test Title")));

        System.out.println(learning.getPriority(1));
        System.out.println(learning.getPriority(2));
        System.out.println(learning.getPriority(3));
        System.out.println(learning.getPriority(5));
    }
}
