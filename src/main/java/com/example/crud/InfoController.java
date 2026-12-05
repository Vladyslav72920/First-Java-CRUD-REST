package com.example.crud;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of(
                "studentId", "72920",
                "applicationName", "First-Java-CRUD-REST",
                "version", "1.0.0");
    }
}