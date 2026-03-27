package com.project.mentalwellness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.mentalwellness.model.Mood;

public interface MoodRepository extends JpaRepository<Mood, Long> {

}