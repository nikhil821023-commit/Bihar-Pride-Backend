package com.bihar.service;

import com.bihar.entity.GlobalImpact;
import com.bihar.repository.GlobalImpactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class GlobalImpactService {
    private final GlobalImpactRepository repo;
    public List<GlobalImpact> getAll() { return repo.findAll(); }
    public GlobalImpact save(GlobalImpact g) { return repo.save(g); }
    public void delete(Long id) { repo.deleteById(id); }
}