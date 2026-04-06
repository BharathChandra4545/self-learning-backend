package com.klu.repo;

import com.klu.entity.CodingContest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodingContestRepository extends JpaRepository<CodingContest, Integer> {
}