package com.bihar.controller;

import com.bihar.entity.CultureItem;
import com.bihar.service.CultureItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/culture")
@RequiredArgsConstructor
public class CultureItemController {
    private final CultureItemService service;

    @GetMapping public List<CultureItem> getAll() { return service.getAll(); }
    @PostMapping public CultureItem create(@RequestBody CultureItem c) { return service.save(c); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}