package main.java.com;

public record SMSNotification (String phoneNumber , String message ) implements Notification {
}
