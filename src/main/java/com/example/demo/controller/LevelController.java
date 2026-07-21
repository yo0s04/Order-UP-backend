package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.response.LevelDto;
import com.example.demo.service.LevelService;

@RestController
@RequestMapping("/api/levels")
public class LevelController {

    private final LevelService levelService;

    public LevelController(LevelService levelService) {
        this.levelService = levelService;
    }

    @GetMapping
    public List<LevelDto> getAllLevels() {
        return levelService.getAllLevels();
    }

    @GetMapping("/{levelNumber}")
    public LevelDto getLevelByNumber(@PathVariable int levelNumber) {
        return levelService.getLevelByNumber(levelNumber);
    }
}