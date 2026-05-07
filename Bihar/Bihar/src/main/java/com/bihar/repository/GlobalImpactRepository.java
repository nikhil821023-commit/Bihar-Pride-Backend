package com.bihar.repository;

import com.bihar.entity.GlobalImpact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GlobalImpactRepository extends JpaRepository<GlobalImpact, Long> {}