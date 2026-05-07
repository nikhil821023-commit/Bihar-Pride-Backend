package com.bihar.repository;

import com.bihar.entity.DevelopmentStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevelopmentStatRepository extends JpaRepository<DevelopmentStat, Long> {}