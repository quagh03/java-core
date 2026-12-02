package com.huylq.designpatterns.creational.singleton;

/**
 * Simple Lazy Singleton
 * PROBLEM: Not thread-safe.
 *  Two threads can both see instance == null, both enter the
 *  if-block, and each create a separate object.
 */
public class SimpleLazySingleton {

  private static SimpleLazySingleton instance;

  private SimpleLazySingleton() {}

  public static SimpleLazySingleton getInstance() {
    if (instance == null) {
      instance = new SimpleLazySingleton();
    }
    return instance;
  }

}
