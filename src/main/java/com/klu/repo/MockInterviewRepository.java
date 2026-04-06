package com.klu.repo;

import com.klu.entity.MockInterview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MockInterviewRepository extends JpaRepository<MockInterview, Integer> {
}