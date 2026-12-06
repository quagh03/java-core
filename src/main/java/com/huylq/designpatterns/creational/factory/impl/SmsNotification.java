package com.huylq.designpatterns.creational.factory.impl;

import com.huylq.designpatterns.creational.factory.Notification;

public class SmsNotification implements Notification {

  private final String recipient;

  public SmsNotification(String recipient) {
    this.recipient = recipient;
  }

  @Override
  public void send(String message) {
    System.out.println("[SMS] " + recipient + " received: " + message);
  }

}
