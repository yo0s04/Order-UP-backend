package com.example.demo.dto.response;

import java.util.List;

public class LevelDto {

    private int levelNumber;
    private String name;
    private int timeLimitSeconds;
    private int maxConcurrentCustomers;
    private int customerPatienceSeconds;
    private long unlockScore;
    private List<String> ingredients;
    private List<Integer> starThresholds;
    private List<MenuItemDto> menu;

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

    public List<MenuItemDto> getMenu() { return menu; }
    public void setMenu(List<MenuItemDto> menu) { this.menu = menu; }
}