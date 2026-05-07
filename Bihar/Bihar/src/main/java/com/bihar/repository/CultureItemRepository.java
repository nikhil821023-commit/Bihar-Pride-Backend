package com.bihar.repository;

import com.bihar.entity.CultureItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CultureItemRepository extends JpaRepository<CultureItem, Long> {}