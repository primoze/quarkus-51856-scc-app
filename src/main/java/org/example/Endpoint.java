package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Endpoint {

  private final int grpc;
  private final int http;
//  private final String appLevelValue;
//  private final String appProfileLevelValue;

  public Endpoint(
      @Value("${quarkus.grpc.server.port}") int grpc,
      @Value("${quarkus.http.port}") int http
//      @Value("${app.level.value}") String appLevelValue,
//      @Value("${app-profile.level.value}") String appProfileLevelValue
  ) {
    this.grpc = grpc;
    this.http = http;
//    this.appLevelValue = appLevelValue;
//    this.appProfileLevelValue = appProfileLevelValue;
  }

  @GetMapping(path = "/value")
  public Ret value() {
    return new Ret(String.valueOf(grpc), String.valueOf(http));
  }
}

record Ret(String grpc, String http) {}
