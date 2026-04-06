package com.klu.repo;

import com.klu.entity.Webinar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WebinarRepository extends JpaRepository<Webinar, Integer> {
}