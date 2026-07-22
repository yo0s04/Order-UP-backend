package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.response.LevelDto;
import com.example.demo.dto.response.MenuItemDto;
import com.example.demo.entity.Level;
import com.example.demo.entity.MenuItem;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.LevelRepository;

@Service
public class LevelService {

    private final LevelRepository levelRepository;

    public LevelService(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public List<LevelDto> getAllLevels() {
        return levelRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public LevelDto getLevelByNumber(int levelNumber) {
        Level level = levelRepository.findByLevelNumber(levelNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Level not found: " + levelNumber));
        return toDto(level);
    }

    private LevelDto toDto(Level level) {
        LevelDto dto = new LevelDto();
        dto.setLevelNumber(level.getLevelNumber());
        dto.setName(level.getName());
        dto.setTimeLimitSeconds(level.getTimeLimitSeconds());
        dto.setMaxConcurrentCustomers(level.getMaxConcurrentCustomers());
        dto.setCustomerPatienceSeconds(level.getCustomerPatienceSeconds());
        dto.setUnlockScore(level.getUnlockScore());
        dto.setMinSpawnIntervalMs(level.getMinSpawnIntervalMs());
        dto.setMaxSpawnIntervalMs(level.getMaxSpawnIntervalMs());
        dto.setIngredients(level.getIngredients());
        dto.setStarThresholds(level.getStarThresholds());
        dto.setMenu(level.getMenuItems().stream()
                .map(this::toMenuItemDto)
                .toList());
        return dto;
    }

    private MenuItemDto toMenuItemDto(MenuItem item) {
        MenuItemDto dto = new MenuItemDto();
        dto.setMenuId(item.getMenuId());
        dto.setName(item.getName());
        dto.setIngredients(item.getIngredients());
        return dto;
    }
}