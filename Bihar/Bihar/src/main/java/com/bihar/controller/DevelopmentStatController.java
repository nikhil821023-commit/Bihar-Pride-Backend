package com.bihar.controller;

import com.bihar.entity.DevelopmentStat;
import com.bihar.service.DevelopmentStatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/development-stats")
@RequiredArgsConstructor
public class DevelopmentStatController {
    private final DevelopmentStatService service;

    @GetMapping public List<DevelopmentStat> getAll() { return service.getAll(); }
    @PostMapping public DevelopmentStat create(@RequestBody DevelopmentStat d) { return service.save(d); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}