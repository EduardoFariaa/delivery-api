package com.deliverytech.delivery_api.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "timestamp", LocalDateTime.now().toString(),
            "service", "Delivery API",
            "javaVersion", System.getProperty("java.version")
        );
    }

    @GetMapping("/info")
    public AppInfo info() {
        return new AppInfo(
            "Delivery Tech API",
            "1.0.0",
            "[Seu Nome]",
            "JDK 11",
            "Spring Boot 3.2.x"
        );
    }

    // Classe interna estática para substituir o record (incompatível com Java 11)
    public static class AppInfo {
        private final String application;
        private final String version;
        private final String developer;
        private final String javaVersion;
        private final String framework;

        public AppInfo(String application, String version, String developer, String javaVersion, String framework) {
            this.application = application;
            this.version = version;
            this.developer = developer;
            this.javaVersion = javaVersion;
            this.framework = framework;
        }

        public String getApplication() { return application; }
        public String getVersion() { return version; }
        public String getDeveloper() { return developer; }
        public String getJavaVersion() { return javaVersion; }
        public String getFramework() { return framework; }
    }
}