package com.gameengine.persistence;

import java.util.*;

public class SaveManager {
    private static SaveManager instance;
    private Map<String, GameSave> saves;
    private GameSave currentSave;

    private SaveManager() {
        this.saves = new HashMap<>();
    }

    public static SaveManager getInstance() {
        if (instance == null) {
            instance = new SaveManager();
        }
        return instance;
    }

    public GameSave createSave(String saveName) {
        GameSave save = new GameSave(saveName);
        saves.put(saveName, save);
        currentSave = save;
        return save;
    }

    public GameSave loadSave(String saveName) {
        GameSave save = saves.get(saveName);
        if (save != null) {
            currentSave = save;
        }
        return save;
    }

    public void deleteSave(String saveName) {
        saves.remove(saveName);
        if (currentSave != null && currentSave.getSaveName().equals(saveName)) {
            currentSave = null;
        }
    }

    public void quickSave() {
        if (currentSave != null) {
            currentSave.setPlayTime(currentSave.getPlayTime() + 0.016f);
        }
    }

    public Collection<GameSave> getAllSaves() {
        return saves.values();
    }

    public GameSave getCurrentSave() { return currentSave; }
    public void setCurrentSave(GameSave save) { this.currentSave = save; }
    public int getSaveCount() { return saves.size(); }
    public boolean hasSave(String saveName) { return saves.containsKey(saveName); }
}

