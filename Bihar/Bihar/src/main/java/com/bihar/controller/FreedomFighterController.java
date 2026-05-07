package com.bihar.controller;

import com.bihar.entity.FreedomFighter;
import com.bihar.service.FreedomFighterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/freedom-fighters")
@RequiredArgsConstructor
public class FreedomFighterController {
    private final FreedomFighterService service;

    @GetMapping public List<FreedomFighter> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public FreedomFighter getById(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public FreedomFighter create(@RequestBody FreedomFighter f) { return service.save(f); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}