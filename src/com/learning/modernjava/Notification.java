package com.learning.modernjava;

sealed interface Notification permits EmailNotification,SMSNotification,PushNotification{

}
