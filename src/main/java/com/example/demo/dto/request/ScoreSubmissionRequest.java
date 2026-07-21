package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ScoreSubmissionRequest {

    @NotNull
    private Integer levelNumber;

    @NotNull
    @Min(0)
    private Integer score;

    @NotNull
    @Min(0)
    private Integer servedCount;

    @NotNull
    @Min(0)
    private Integer failedCount;

    public Integer getLevelNumber() { return levelNumber; }
    public void setLevelNumber(Integer levelNumber) { this.levelNumber = levelNumber; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public Integer getServedCount() { return servedCount; }
    public void setServedCount(Integer servedCount) { this.servedCount = servedCount; }

    public Integer getFailedCount() { return failedCount; }
    public void setFailedCount(Integer failedCount) { this.failedCount = failedCount; }
}