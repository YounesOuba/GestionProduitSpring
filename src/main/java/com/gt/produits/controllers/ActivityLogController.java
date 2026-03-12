package com.gt.produits.controllers;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Collections;
import java.util.List;

@RestController
public class ActivityLogController {
    @GetMapping("/api/logs")
    public List<Object> getLogs() {
        return Collections.emptyList();
    }
}
