package com.huylq.designpatterns.creational.singleton;

/**
 * Double-checked locking singleton
 * 
 * This implementation is thread-safe and efficient.
 * It uses a double-checked locking mechanism to ensure that the instance is created only once.
 * It uses a volatile keyword to ensure that the instance is created before it is used.
 * It uses a synchronized block to ensure that the instance is created only once.
 */
public class ThreadSafeDoubleLockCheckSingleton {
  /**
   * The instance of the singleton.
   * When a thread modify the value of a volatile variable, other threads will see the new value according to the rules of the Java Memory Model.
   */
  private static volatile ThreadSafeDoubleLockCheckSingleton instance;

  public static ThreadSafeDoubleLockCheckSingleton getInstance() {
    if (instance == null) {
      synchronized (ThreadSafeDoubleLockCheckSingleton.class) {
        if (instance == null) {
          instance = new ThreadSafeDoubleLockCheckSingleton();
        }
      }
    }
    return instance;
  }
}
