package com.huylq.designpatterns.behavioral.strategy;

import com.huylq.designpatterns.behavioral.strategy.impl.PublicTransportStrategy;
import com.huylq.designpatterns.behavioral.strategy.impl.RoadStrategy;

public class DemoNavigator {

  public static void main(String[] args) {
    String from = "Hanoi";
    String to = "HCM";

    Navigator navWithPublicTransport = new Navigator(new PublicTransportStrategy());
    navWithPublicTransport.route(from, to);

    Navigator navWithRoad = new Navigator(new RoadStrategy());
    navWithRoad.route(from, to);
  }

}
