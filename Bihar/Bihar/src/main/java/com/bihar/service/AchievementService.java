package com.bihar.service;

import com.bihar.entity.Achievement;
import com.bihar.repository.AchievementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class AchievementService {
    private final AchievementRepository repo;
    public List<Achievement> getAll() { return repo.findAll(); }
    public Achievement save(Achievement a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
}