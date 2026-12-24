package com.siva.devsecops;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> healthCheck() {

        Map<String, String> response = new HashMap<>();

        response.put("status", "UP");
        response.put("application", "Multi-Cloud DevSecOps Platform");
        response.put("message", "Application is running successfully!");

        return response;
    }
}
