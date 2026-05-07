package com.bihar.service;

import com.bihar.entity.District;
import com.bihar.repository.DistrictRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class DistrictService {
    private final DistrictRepository repo;
    public List<District> getAll() { return repo.findAll(); }
    public District save(District d) { return repo.save(d); }
    public void delete(Long id) { repo.deleteById(id); }
}