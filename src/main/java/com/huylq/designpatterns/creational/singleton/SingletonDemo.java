package com.huylq.designpatterns.creational.singleton;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingletonDemo {
  public static void main(String[] args) {
    try {
      singletonThreadSafeTesting(SimpleLazySingleton::getInstance);
      singletonThreadSafeTesting(ThreadSafeDoubleLockCheckSingleton::getInstance);
    } catch (Exception e) {
      System.out.println("Exception e: " + Arrays.toString(e.getStackTrace()));
    }
  }

  public static void singletonThreadSafeTesting(SingletonContract<?> singleton) throws InterruptedException {
    System.out.println("\nSingleton thread-safe testing");
    int threadCount = 100;
    ExecutorService pool = Executors.newFixedThreadPool(threadCount);
    CopyOnWriteArrayList<Object> seen = new CopyOnWriteArrayList<>();
    CountDownLatch latch = new CountDownLatch(threadCount);

    for (int i = 0; i < threadCount; i++) {
      pool.submit(() -> {
        try {
          seen.add(singleton.getInstance());
        } finally {
          latch.countDown();
        }
      });
    }

    latch.await();
    pool.shutdown();

    IdentityHashMap<Object, Boolean> unique = new IdentityHashMap<>();
    for (Object instance : seen) {
      unique.put(instance, Boolean.TRUE);
    }

    System.out.println("Threads launched : " + threadCount);
    System.out.println("Distinct objects (should be only 1) : " + unique.size());
  }
}
