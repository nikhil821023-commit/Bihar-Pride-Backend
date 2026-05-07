package com.bihar.service;

import com.bihar.entity.CultureItem;
import com.bihar.repository.CultureItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class CultureItemService {
    private final CultureItemRepository repo;
    public List<CultureItem> getAll() { return repo.findAll(); }
    public CultureItem save(CultureItem c) { return repo.save(c); }
    public void delete(Long id) { repo.deleteById(id); }
}