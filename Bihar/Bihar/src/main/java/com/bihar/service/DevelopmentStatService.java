package com.bihar.service;

import com.bihar.entity.DevelopmentStat;
import com.bihar.repository.DevelopmentStatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class DevelopmentStatService {
    private final DevelopmentStatRepository repo;
    public List<DevelopmentStat> getAll() { return repo.findAll(); }
    public DevelopmentStat save(DevelopmentStat d) { return repo.save(d); }
    public void delete(Long id) { repo.deleteById(id); }
}