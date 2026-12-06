package com.huylq.designpatterns.creational.factory;

import com.huylq.designpatterns.creational.factory.impl.SmsNotification;

/**
 * Factory Method pattern — the abstract creator.
 *
 * It declares {@link #createNotification(String)}, the factory method, which
 * defers the choice of concrete {@link Notification} to a subclass. Client
 * code is decoupled from the concrete classes: it only ever knows this
 * interface, so a new channel can be added without changing the demo.
 */
public abstract class NotificationFactory {

  /**
   * Factory method: a subclass creates a concrete {@link Notification} for the
   * given {@code recipient}.
   */
  public abstract Notification createNotification(String recipient);

}
