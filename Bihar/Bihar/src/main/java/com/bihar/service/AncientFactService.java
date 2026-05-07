package com.bihar.service;

import com.bihar.entity.AncientFact;
import com.bihar.repository.AncientFactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class AncientFactService {
    private final AncientFactRepository repo;
    public List<AncientFact> getAll() { return repo.findAll(); }
    public AncientFact save(AncientFact a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
}