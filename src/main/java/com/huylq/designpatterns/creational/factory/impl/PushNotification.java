package com.huylq.designpatterns.creational.factory.impl;

import com.huylq.designpatterns.creational.factory.Notification;

public class PushNotification implements Notification {

  private final String recipient;

  public PushNotification(String recipient) {
    this.recipient = recipient;
  }

  @Override
  public void send(String message) {
    System.out.println("[PUSH] " + recipient + " received: " + message);
  }

}
