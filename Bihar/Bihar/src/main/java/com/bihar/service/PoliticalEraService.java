package com.bihar.service;

import com.bihar.entity.PoliticalEra;
import com.bihar.repository.PoliticalEraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class PoliticalEraService {
    private final PoliticalEraRepository repo;
    public List<PoliticalEra> getAll() { return repo.findAll(); }
    public PoliticalEra save(PoliticalEra p) { return repo.save(p); }
    public void delete(Long id) { repo.deleteById(id); }
}