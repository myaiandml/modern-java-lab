package com.learning.modernjava;

public record SMSNotification (String phoneNumber , String message ) implements Notification {
}
