package com.bihar.repository;

import com.bihar.entity.FreedomFighter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FreedomFighterRepository extends JpaRepository<FreedomFighter, Long> {}