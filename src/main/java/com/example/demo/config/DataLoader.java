package com.example.demo.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Level;
import com.example.demo.entity.MenuItem;
import com.example.demo.repository.LevelRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final LevelRepository levelRepository;

    public DataLoader(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    @Override
    public void run(String... args) {
        if (levelRepository.count() > 0) return; // 既にデータがあれば何もしない

        // --- ステージ1: 朝食タイム ---
        Level level1 = new Level(1, "朝食タイム", 60, 2, 10, 400);
        level1.setIngredients(List.of("パン", "たまご", "レタス", "トマト", "チーズ"));
        level1.setStarThresholds(List.of(300, 600, 900));
        level1.addMenuItem(new MenuItem("l1_toast", "シンプルトースト", List.of("パン", "チーズ")));
        level1.addMenuItem(new MenuItem("l1_salad", "モーニングサラダ", List.of("レタス", "トマト")));
        level1.addMenuItem(new MenuItem("l1_sandwich", "たまごサンド", List.of("パン", "たまご", "レタス")));
        levelRepository.save(level1);

        // --- ステージ2: ランチラッシュ ---
        Level level2 = new Level(2, "ランチラッシュ", 60, 3, 8, 600);
        level2.setIngredients(List.of("パン", "たまご", "レタス", "トマト", "チーズ", "ベーコン", "たまねぎ"));
        level2.setStarThresholds(List.of(500, 900, 1300));
        level2.addMenuItem(new MenuItem("l2_burger", "定番バーガー", List.of("パン", "チーズ", "ベーコン")));
        level2.addMenuItem(new MenuItem("l2_blt", "BLTサンド", List.of("パン", "ベーコン", "レタス", "トマト")));
        level2.addMenuItem(new MenuItem("l2_saladbowl", "デラックスサラダ", List.of("レタス", "トマト", "たまねぎ")));
        level2.addMenuItem(new MenuItem("l2_eggmuffin", "エッグマフィン", List.of("パン", "たまご", "チーズ")));
        levelRepository.save(level2);

        // --- ステージ3: ディナーの修羅場 ---
        Level level3 = new Level(3, "ディナーの修羅場", 60, 4, 7, Long.MAX_VALUE);
        level3.setIngredients(List.of("パン", "たまご", "レタス", "トマト", "チーズ", "ベーコン", "たまねぎ", "パティ", "ピクルス"));
        level3.setStarThresholds(List.of(700, 1200, 1800));
        level3.addMenuItem(new MenuItem("l3_deluxeburger", "デラックスバーガー", List.of("パン", "パティ", "チーズ", "ピクルス")));
        level3.addMenuItem(new MenuItem("l3_clubsandwich", "クラブサンド", List.of("パン", "ベーコン", "たまご", "レタス", "トマト")));
        level3.addMenuItem(new MenuItem("l3_onionrings", "オニオンスペシャル", List.of("たまねぎ", "チーズ")));
        level3.addMenuItem(new MenuItem("l3_fulldinner", "シェフのディナープレート", List.of("パティ", "たまねぎ", "トマト", "チーズ")));
        levelRepository.save(level3);
    }
}