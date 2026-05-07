package com.bihar.repository;

import com.bihar.entity.FutureProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FutureProjectRepository extends JpaRepository<FutureProject, Long> {}