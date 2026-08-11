package main.java.com;

public record PushNotification (String deviceId , String title) implements Notification {
}
