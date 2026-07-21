package com.example.demo.dto.response;

public class ScoreResultResponse {

    private Long recordId;
    private int levelNumber;
    private int score;
    private int servedCount;
    private int failedCount;
    private int stars;
    private boolean nextLevelUnlocked;
    private Integer nextLevelNumber;
    private boolean isHighScore;

    public Long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }

    public int getLevelNumber() { return levelNumber; }
    public void setLevelNumber(int levelNumber) { this.levelNumber = levelNumber; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getServedCount() { return servedCount; }
    public void setServedCount(int servedCount) { this.servedCount = servedCount; }

    public int getFailedCount() { return failedCount; }
    public void setFailedCount(int failedCount) { this.failedCount = failedCount; }

    public int getStars() { return stars; }
    public void setStars(int stars) { this.stars = stars; }

    public boolean isNextLevelUnlocked() { return nextLevelUnlocked; }
    public void setNextLevelUnlocked(boolean nextLevelUnlocked) { this.nextLevelUnlocked = nextLevelUnlocked; }

    public Integer getNextLevelNumber() { return nextLevelNumber; }
    public void setNextLevelNumber(Integer nextLevelNumber) { this.nextLevelNumber = nextLevelNumber; }

    public boolean isHighScore() { return isHighScore; }
    public void setHighScore(boolean highScore) { isHighScore = highScore; }
}