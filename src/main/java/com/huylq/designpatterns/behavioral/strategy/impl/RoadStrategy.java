package com.huylq.designpatterns.behavioral.strategy.impl;

import com.huylq.designpatterns.behavioral.strategy.RoutePlanStrategy;

public class RoadStrategy implements RoutePlanStrategy {

  @Override
  public void buildRoute(String from, String to) {
    System.out.println("Route from " + from + " to " + to + " built by RoadStrategy");
  }

}
