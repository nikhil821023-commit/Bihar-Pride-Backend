package com.bihar.controller;

import com.bihar.entity.AncientFact;
import com.bihar.service.AncientFactService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ancient-facts")
@RequiredArgsConstructor
public class AncientFactController {
    private final AncientFactService service;

    @GetMapping public List<AncientFact> getAll() { return service.getAll(); }
    @PostMapping public AncientFact create(@RequestBody AncientFact a) { return service.save(a); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}