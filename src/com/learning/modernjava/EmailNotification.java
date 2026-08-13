package com.learning.modernjava;

public record EmailNotification(
        String email,
        String subject)
        implements  Notification{
}
