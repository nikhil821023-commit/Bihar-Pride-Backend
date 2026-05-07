package com.bihar.controller;

import com.bihar.entity.District;
import com.bihar.service.DistrictService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/districts")
@RequiredArgsConstructor
public class DistrictController {
    private final DistrictService service;

    @GetMapping public List<District> getAll() { return service.getAll(); }
    @PostMapping public District create(@RequestBody District d) { return service.save(d); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}