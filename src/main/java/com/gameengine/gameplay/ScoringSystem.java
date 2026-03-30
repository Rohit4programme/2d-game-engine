package com.gameengine.gameplay;

import java.util.*;

public class ScoringSystem {

    public static class Achievement {
        public String id;
        public String name;
        public String description;
        public int points;
        public boolean unlocked;
        public long unlockedTime;

        public Achievement(String id, String name, int points) {
            this.id = id;
            this.name = name;
            this.points = points;
            this.unlocked = false;
        }
    }

    private long totalScore;
    private int level;
    private int experience;
    private int experienceToNextLevel;
    private Map<String, Achievement> achievements;
    private Runnable onLevelUp;
    private Runnable onAchievementUnlocked;

    public ScoringSystem() {
        this.totalScore = 0;
        this.level = 1;
        this.experience = 0;
        this.experienceToNextLevel = 100;
        this.achievements = new HashMap<>();
    }

    public void addScore(long points) {
        totalScore += points;
    }

    public void addExperience(int xp) {
        experience += xp;
        while (experience >= experienceToNextLevel) {
            levelUp();
        }
    }

    private void levelUp() {
        level++;
        experience -= experienceToNextLevel;
        experienceToNextLevel = (int)(experienceToNextLevel * 1.1f);
        if (onLevelUp != null) {
            onLevelUp.run();
        }
    }

    public void registerAchievement(Achievement achievement) {
        achievements.put(achievement.id, achievement);
    }

    public void unlockAchievement(String achievementId) {
        Achievement achievement = achievements.get(achievementId);
        if (achievement != null && !achievement.unlocked) {
            achievement.unlocked = true;
            achievement.unlockedTime = System.currentTimeMillis();
            addScore(achievement.points);
            if (onAchievementUnlocked != null) {
                onAchievementUnlocked.run();
            }
        }
    }

    public float getLevelProgress() {
        return (float)experience / experienceToNextLevel;
    }

    public List<Achievement> getUnlockedAchievements() {
        List<Achievement> unlocked = new ArrayList<>();
        for (Achievement a : achievements.values()) {
            if (a.unlocked) {
                unlocked.add(a);
            }
        }
        return unlocked;
    }

    public long getTotalScore() { return totalScore; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public int getAchievementCount() { return achievements.size(); }
    public int getUnlockedAchievementCount() { return (int)achievements.values().stream().filter(a -> a.unlocked).count(); }

    public void setOnLevelUp(Runnable callback) { this.onLevelUp = callback; }
    public void setOnAchievementUnlocked(Runnable callback) { this.onAchievementUnlocked = callback; }
}

