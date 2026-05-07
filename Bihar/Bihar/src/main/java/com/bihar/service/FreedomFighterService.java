package com.bihar.service;

import com.bihar.entity.FreedomFighter;
import com.bihar.repository.FreedomFighterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class FreedomFighterService {
    private final FreedomFighterRepository repo;
    public List<FreedomFighter> getAll() { return repo.findAll(); }
    public FreedomFighter getById(Long id) { return repo.findById(id).orElseThrow(); }
    public FreedomFighter save(FreedomFighter f) { return repo.save(f); }
    public void delete(Long id) { repo.deleteById(id); }
}