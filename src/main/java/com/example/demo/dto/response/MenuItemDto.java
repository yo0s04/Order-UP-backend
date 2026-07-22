package com.example.demo.dto.response;

import java.util.List;

public class MenuItemDto {

    private String menuId;
    private String name;
    private List<String> ingredients;

    public String getMenuId() { return menuId; }
    public void setMenuId(String menuId) { this.menuId = menuId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
}