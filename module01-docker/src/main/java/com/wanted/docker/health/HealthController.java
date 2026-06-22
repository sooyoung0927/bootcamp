package com.wanted.docker.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    // application 동작 여부 확인하는 핸들러 메서드
    @GetMapping("/health")
    public Map<String, String> health(){
        return Map.of("status","alive");
    }
}
