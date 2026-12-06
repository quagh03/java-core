package com.huylq.designpatterns.creational.factory;

import com.huylq.designpatterns.creational.factory.impl.EmailNotificationFactory;
import com.huylq.designpatterns.creational.factory.impl.PushNotificationFactory;
import com.huylq.designpatterns.creational.factory.impl.SmsNotificationFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NotificationFactoryDemo {

  public static void main(String[] args) {
    String recipient = "huylq@example.com";
    String message = "Your order #1024 has shipped.";

    List<NotificationFactory> factories = Arrays.asList(
        new EmailNotificationFactory(),
        new SmsNotificationFactory(),
        new PushNotificationFactory()
    );

    for (NotificationFactory factory : factories) {
      Notification notification = factory.createNotification(recipient);
      notification.send(message);
    }
  }

}
