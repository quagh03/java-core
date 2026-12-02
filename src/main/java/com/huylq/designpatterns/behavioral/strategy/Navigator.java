package com.huylq.designpatterns.behavioral.strategy;

public class Navigator {
  private RoutePlanStrategy routePlanStrategy;

  public void route(String from, String to) {
    routePlanStrategy.buildRoute(from, to);
  }

  public Navigator(RoutePlanStrategy routePlanStrategy) {
    this.routePlanStrategy = routePlanStrategy;
  }

}
