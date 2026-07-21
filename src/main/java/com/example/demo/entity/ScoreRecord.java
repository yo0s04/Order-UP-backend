package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "score_records")
public class ScoreRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int levelNumber;
    private int score;
    private int servedCount;
    private int failedCount;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    public ScoreRecord() {
    }

    public ScoreRecord(int levelNumber, int score, int servedCount, int failedCount) {
        this.levelNumber = levelNumber;
        this.score = score;
        this.servedCount = servedCount;
        this.failedCount = failedCount;
        this.recordedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getLevelNumber() { return levelNumber; }
    public void setLevelNumber(int levelNumber) { this.levelNumber = levelNumber; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getServedCount() { return servedCount; }
    public void setServedCount(int servedCount) { this.servedCount = servedCount; }

    public int getFailedCount() { return failedCount; }
    public void setFailedCount(int failedCount) { this.failedCount = failedCount; }

    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
}