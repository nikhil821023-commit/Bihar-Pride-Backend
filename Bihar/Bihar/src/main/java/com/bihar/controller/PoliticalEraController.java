package com.bihar.controller;

import com.bihar.entity.PoliticalEra;
import com.bihar.service.PoliticalEraService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/political-eras")
@RequiredArgsConstructor
public class PoliticalEraController {
    private final PoliticalEraService service;

    @GetMapping public List<PoliticalEra> getAll() { return service.getAll(); }
    @PostMapping public PoliticalEra create(@RequestBody PoliticalEra p) { return service.save(p); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}