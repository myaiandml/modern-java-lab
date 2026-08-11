package main.java.com;

sealed interface Notification permits EmailNotification,SMSNotification,PushNotification{

}
