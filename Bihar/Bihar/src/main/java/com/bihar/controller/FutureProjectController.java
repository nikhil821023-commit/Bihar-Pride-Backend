package com.bihar.controller;

import com.bihar.entity.FutureProject;
import com.bihar.service.FutureProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/future-projects")
@RequiredArgsConstructor
public class FutureProjectController {
    private final FutureProjectService service;

    @GetMapping public List<FutureProject> getAll() { return service.getAll(); }
    @PostMapping public FutureProject create(@RequestBody FutureProject f) { return service.save(f); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}