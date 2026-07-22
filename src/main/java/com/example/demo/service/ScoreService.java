package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.request.ScoreSubmissionRequest;
import com.example.demo.dto.response.ScoreResultResponse;
import com.example.demo.entity.Level;
import com.example.demo.entity.ScoreRecord;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.LevelRepository;
import com.example.demo.repository.ScoreRecordRepository;

@Service
public class ScoreService {

    private final ScoreRecordRepository scoreRecordRepository;
    private final LevelRepository levelRepository;

    public ScoreService(ScoreRecordRepository scoreRecordRepository, LevelRepository levelRepository) {
        this.scoreRecordRepository = scoreRecordRepository;
        this.levelRepository = levelRepository;
    }

    @Transactional
    public ScoreResultResponse submitScore(ScoreSubmissionRequest request) {
        Level level = levelRepository.findByLevelNumber(request.getLevelNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Level not found: " + request.getLevelNumber()));

        ScoreRecord entity = new ScoreRecord(
                request.getLevelNumber(),
                request.getScore(),
                request.getServedCount(),
                request.getFailedCount()
        );
        ScoreRecord saved = scoreRecordRepository.save(entity);

        List<ScoreRecord> ranking = scoreRecordRepository
                .findByLevelNumberOrderByScoreDesc(request.getLevelNumber());
        boolean isHighScore = !ranking.isEmpty() && ranking.get(0).getId().equals(saved.getId());

        int stars = calculateStars(request.getScore(), level.getStarThresholds());

        boolean unlocked = request.getScore() >= level.getUnlockScore();
        boolean nextLevelExists = levelRepository.findByLevelNumber(request.getLevelNumber() + 1).isPresent();
        boolean nextLevelUnlocked = unlocked && nextLevelExists;

        ScoreResultResponse response = new ScoreResultResponse();
        response.setRecordId(saved.getId());
        response.setLevelNumber(saved.getLevelNumber());
        response.setScore(saved.getScore());
        response.setServedCount(saved.getServedCount());
        response.setFailedCount(saved.getFailedCount());
        response.setStars(stars);
        response.setNextLevelUnlocked(nextLevelUnlocked);
        response.setNextLevelNumber(nextLevelUnlocked ? request.getLevelNumber() + 1 : null);
        response.setHighScore(isHighScore);
        return response;
    }

    // gameLogic.js の calculateStars と同じロジック
    private int calculateStars(int score, List<Integer> starThresholds) {
        int stars = 0;
        for (int threshold : starThresholds) {
            if (score >= threshold) stars++;
        }
        return stars;
    }
}