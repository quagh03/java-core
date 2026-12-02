package com.huylq.designpatterns.creational.singleton;

/**
 * Access contract for any singleton.
 *
 * A singleton class does not implement this interface. It keeps a private
 * constructor and a static {@code getInstance()}. Call sites bind that static
 * method with a method reference, for example {@code SimpleLazySingleton::getInstance}.
 * The same test can then run against a later thread-safe singleton without
 * opening its constructor or adding an instance method.
 */
@FunctionalInterface
public interface SingletonContract<T> {
  T getInstance();
}
