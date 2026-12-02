package com.huylq.designpatterns.creational.singleton;

public class ThreadSafeDoubleLockCheckSingleton {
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
