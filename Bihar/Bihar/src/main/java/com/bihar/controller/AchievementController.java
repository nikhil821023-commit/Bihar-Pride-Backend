package com.bihar.controller;

import com.bihar.entity.Achievement;
import com.bihar.service.AchievementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@RequiredArgsConstructor
public class AchievementController {
    private final AchievementService service;

    @GetMapping public List<Achievement> getAll() { return service.getAll(); }
    @PostMapping public Achievement create(@RequestBody Achievement a) { return service.save(a); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}