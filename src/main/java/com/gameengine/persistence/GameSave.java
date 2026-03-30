package com.gameengine.persistence;

import java.util.*;

public class GameSave {
    public String saveName;
    public long timestamp;
    public Map<String, Object> gameData;
    public String currentLevel;
    public Map<String, Integer> playerStats;
    public List<String> inventory;
    public float playTime;

    public GameSave(String saveName) {
        this.saveName = saveName;
        this.timestamp = System.currentTimeMillis();
        this.gameData = new HashMap<>();
        this.playerStats = new HashMap<>();
        this.inventory = new ArrayList<>();
        this.playTime = 0;
    }

    public void setData(String key, Object value) {
        gameData.put(key, value);
    }

    public Object getData(String key) {
        return gameData.get(key);
    }

    public void setStat(String statName, int value) {
        playerStats.put(statName, value);
    }

    public int getStat(String statName) {
        return playerStats.getOrDefault(statName, 0);
    }

    public void addInventoryItem(String itemId) {
        inventory.add(itemId);
    }

    public void removeInventoryItem(String itemId) {
        inventory.remove(itemId);
    }

    public String getSaveName() { return saveName; }
    public long getTimestamp() { return timestamp; }
    public String getCurrentLevel() { return currentLevel; }
    public void setCurrentLevel(String level) { this.currentLevel = level; }
    public List<String> getInventory() { return new ArrayList<>(inventory); }
    public float getPlayTime() { return playTime; }
    public void setPlayTime(float time) { this.playTime = time; }

    public String serialize() {
        StringBuilder json = new StringBuilder("{");
        json.append("\"saveName\":\"").append(saveName).append("\",");
        json.append("\"timestamp\":").append(timestamp).append(",");
        json.append("\"playTime\":").append(playTime).append(",");
        json.append("\"currentLevel\":\"").append(currentLevel).append("\"");
        json.append("}");
        return json.toString();
    }
}

