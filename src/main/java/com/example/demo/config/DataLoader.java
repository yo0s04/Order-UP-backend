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
        if (levelRepository.count() > 0) return;

        // --- ステージ1: 一蘭 ---
        Level level1 = new Level(1, "一蘭", 60, 2, 10, 400, 3000, 5000);
        level1.setIngredients(List.of("めん", "スープ", "たまご", "米"));
        level1.setStarThresholds(List.of(300, 600, 900));
        level1.addMenuItem(new MenuItem("l1_tonkotsu", "とんこつラーメン", List.of("めん", "スープ")));
        level1.addMenuItem(new MenuItem("l1_tamago", "たまご", List.of("たまご")));
        level1.addMenuItem(new MenuItem("l1_rice", "白米", List.of("米")));
        levelRepository.save(level1);

        // --- ステージ2: マック ---
        Level level2 = new Level(2, "マック", 60, 3, 8, 600, 2000, 4000);
        level2.setIngredients(List.of("バンズ", "パティ", "チーズ", "レタス", "てりやき", "竜田", "キャベツ", "ポテト", "ナゲット", "コーラ", "メロンソーダ"));
        level2.setStarThresholds(List.of(500, 900, 1300));
        level2.addMenuItem(new MenuItem("l2_cheeseburger", "チーズバーガー", List.of("バンズ", "パティ", "チーズ")));
        level2.addMenuItem(new MenuItem("l2_teriyaki", "てりやきバーガー", List.of("レタス", "てりやき", "バンズ", "パティ")));
        level2.addMenuItem(new MenuItem("l2_chicken_tatsuta", "チキン竜田バーガー", List.of("バンズ", "竜田", "キャベツ")));
        level2.addMenuItem(new MenuItem("l2_potato", "ポテト", List.of("ポテト")));
        
        level2.addMenuItem(new MenuItem("l2_cola", "コーラ", List.of("コーラ")));
        
        levelRepository.save(level2);

        // --- ステージ3: サイゼリヤ ---
        Level level3 = new Level(3, "サイゼリヤ", 60, 4, 7, Long.MAX_VALUE, 1500, 3000);
        level3.setIngredients(List.of("チーズ", "米", "たまご", "エビ", "レタス", "トマト", "チキン", "小麦", "チョコ"));
        level3.setStarThresholds(List.of(700, 1200, 1800));
        level3.addMenuItem(new MenuItem("l3_doria", "ドリア", List.of("チーズ", "米")));
        level3.addMenuItem(new MenuItem("l3_egg_doria", "卵ドリア", List.of("チーズ", "米", "たまご")));
        level3.addMenuItem(new MenuItem("l3_shrimp_salad", "小エビのサラダ", List.of("エビ", "レタス", "トマト")));
        level3.addMenuItem(new MenuItem("l3_chicken_salad", "チキンサラダ", List.of("チキン", "レタス", "トマト")));
        level3.addMenuItem(new MenuItem("l3_spicy_chicken", "辛味チキン", List.of("チキン")));
        level3.addMenuItem(new MenuItem("l3_margherita", "マルゲリータ", List.of("チーズ", "トマト", "小麦")));
        level3.addMenuItem(new MenuItem("l3_rice", "ライス", List.of("米")));
        level3.addMenuItem(new MenuItem("l3_focaccia", "フォッカチオ", List.of("小麦")));
        level3.addMenuItem(new MenuItem("l3_shrimp_doria", "シュリンプドリア", List.of("チーズ", "米", "エビ")));
        level3.addMenuItem(new MenuItem("l3_cake", "ケーキ", List.of("小麦", "たまご", "チョコ")));
        level3.addMenuItem(new MenuItem("l3_tiramisu", "ティラミス", List.of("たまご", "チーズ", "チョコ")));
        levelRepository.save(level3);
    }
}