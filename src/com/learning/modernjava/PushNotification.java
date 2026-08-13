package com.learning.modernjava;

public record PushNotification (String deviceId , String title) implements Notification {
}
