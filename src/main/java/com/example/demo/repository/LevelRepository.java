package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Level;

public interface LevelRepository extends JpaRepository<Level, Long> {
    Optional<Level> findByLevelNumber(int levelNumber);
}