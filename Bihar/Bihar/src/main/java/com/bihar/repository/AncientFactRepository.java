package com.bihar.repository;

import com.bihar.entity.AncientFact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AncientFactRepository extends JpaRepository<AncientFact, Long> {}