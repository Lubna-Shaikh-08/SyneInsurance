package com.spring.controller;

import com.spring.entity.NotificationEntity;
import com.spring.service.NotificationDbService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(origins = "http://localhost:5173")
public class NotificationController {

    private final NotificationDbService dbService;

    public NotificationController(NotificationDbService dbService) {
        this.dbService = dbService;
    }

    @GetMapping
    public List<NotificationEntity> all() {
        return dbService.getAll();
    }

    @DeleteMapping("/{id}")
    public void deleteOne(@PathVariable Long id) {
        dbService.deleteById(id);
    }

    @DeleteMapping("/clear")
    public void clearAll() {
        dbService.clearAll();
    }
}
