package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "levels")
public class Level {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private int levelNumber; // フロントが識別に使う番号 (1, 2, 3...)

    private String name;
    private int timeLimitSeconds;
    private int maxConcurrentCustomers;
    private int customerPatienceSeconds;
    private long unlockScore; // 次ステージ解放に必要なスコア

    @ElementCollection
    @CollectionTable(name = "level_ingredients", joinColumns = @JoinColumn(name = "level_id"))
    @Column(name = "ingredient")
    @OrderColumn(name = "sort_order")
    private List<String> ingredients = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "level_star_thresholds", joinColumns = @JoinColumn(name = "level_id"))
    @Column(name = "threshold")
    @OrderColumn(name = "sort_order")
    private List<Integer> starThresholds = new ArrayList<>();

    @OneToMany(mappedBy = "level", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuItem> menuItems = new ArrayList<>();

    public Level() {
    }

    public Level(int levelNumber, String name, int timeLimitSeconds, int maxConcurrentCustomers,
                 int customerPatienceSeconds, long unlockScore) {
        this.levelNumber = levelNumber;
        this.name = name;
        this.timeLimitSeconds = timeLimitSeconds;
        this.maxConcurrentCustomers = maxConcurrentCustomers;
        this.customerPatienceSeconds = customerPatienceSeconds;
        this.unlockScore = unlockScore;
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
        item.setLevel(this);
    }

    // getter / setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getLevelNumber() { return levelNumber; }
    public void setLevelNumber(int levelNumber) { this.levelNumber = levelNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getTimeLimitSeconds() { return timeLimitSeconds; }
    public void setTimeLimitSeconds(int timeLimitSeconds) { this.timeLimitSeconds = timeLimitSeconds; }

    public int getMaxConcurrentCustomers() { return maxConcurrentCustomers; }
    public void setMaxConcurrentCustomers(int maxConcurrentCustomers) { this.maxConcurrentCustomers = maxConcurrentCustomers; }

    public int getCustomerPatienceSeconds() { return customerPatienceSeconds; }
    public void setCustomerPatienceSeconds(int customerPatienceSeconds) { this.customerPatienceSeconds = customerPatienceSeconds; }

    public long getUnlockScore() { return unlockScore; }
    public void setUnlockScore(long unlockScore) { this.unlockScore = unlockScore; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public List<Integer> getStarThresholds() { return starThresholds; }
    public void setStarThresholds(List<Integer> starThresholds) { this.starThresholds = starThresholds; }

    public List<MenuItem> getMenuItems() { return menuItems; }
    public void setMenuItems(List<MenuItem> menuItems) { this.menuItems = menuItems; }
}