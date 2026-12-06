package com.huylq.designpatterns.creational.factory.impl;

import com.huylq.designpatterns.creational.factory.Notification;

public class EmailNotification implements Notification {

  private final String recipient;

  public EmailNotification(String recipient) {
    this.recipient = recipient;
  }

  @Override
  public void send(String message) {
    System.out.println("[EMAIL] " + recipient + " received: " + message);
  }

}
