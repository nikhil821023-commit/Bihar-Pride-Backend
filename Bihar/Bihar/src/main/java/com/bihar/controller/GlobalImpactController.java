package com.bihar.controller;

import com.bihar.entity.GlobalImpact;
import com.bihar.service.GlobalImpactService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/global-impact")
@RequiredArgsConstructor
public class GlobalImpactController {
    private final GlobalImpactService service;

    @GetMapping public List<GlobalImpact> getAll() { return service.getAll(); }
    @PostMapping public GlobalImpact create(@RequestBody GlobalImpact g) { return service.save(g); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}