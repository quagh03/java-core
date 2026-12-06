package com.huylq.designpatterns.creational.factory;

/**
 * Product interface for the Factory Method pattern.
 *
 * The client code depends on this abstraction, never on a concrete
 * notification type. Each concrete notification lives in the {@code impl}
 * sub-package and is produced by a matching concrete creator, so adding a
 * new channel does not touch the demo.
 */
public interface Notification {

  /**
   * Delivers {@code message} to the recipient this notification was created for.
   */
  void send(String message);

}
