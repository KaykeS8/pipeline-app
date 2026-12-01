package com.pipeline.app.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
  
  @GetMapping("/health")
  public Map<String, String> health() {
    return Map.of(
      "status", "UP",
      "application", "pipeline-app"
    );
  }

  @GetMapping("/")
  public Map<String, String> home() {
    return Map.of(
      "message", "Pipeline app is running!"
    );
  }

  @GetMapping("/info")
  public Map<String, String> info() { 
    return Map.of(
      "application", "pipeline-app",
      "version", "1.0.0",
      "enviroment", "development"
    );
  }
}
