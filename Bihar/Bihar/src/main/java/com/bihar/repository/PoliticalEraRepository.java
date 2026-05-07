package com.bihar.repository;

import com.bihar.entity.PoliticalEra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoliticalEraRepository extends JpaRepository<PoliticalEra, Long> {}