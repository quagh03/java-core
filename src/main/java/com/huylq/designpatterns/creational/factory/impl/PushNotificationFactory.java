package com.huylq.designpatterns.creational.factory.impl;

import com.huylq.designpatterns.creational.factory.Notification;
import com.huylq.designpatterns.creational.factory.NotificationFactory;

public class PushNotificationFactory extends NotificationFactory {

  @Override
  public Notification createNotification(String recipient) {
    return new PushNotification(recipient);
  }

}
