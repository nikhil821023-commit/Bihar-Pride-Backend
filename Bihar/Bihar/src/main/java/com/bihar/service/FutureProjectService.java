package com.bihar.service;

import com.bihar.entity.FutureProject;
import com.bihar.repository.FutureProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class FutureProjectService {
    private final FutureProjectRepository repo;
    public List<FutureProject> getAll() { return repo.findAll(); }
    public FutureProject save(FutureProject f) { return repo.save(f); }
    public void delete(Long id) { repo.deleteById(id); }
}