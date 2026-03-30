package com.gameengine.audio;

import java.util.*;

public class AudioManager {
    private static AudioManager instance;
    private Map<String, AudioClip> soundLibrary;
    private float masterVolume;
    private float musicVolume;
    private float sfxVolume;
    private String currentMusic;

    private AudioManager() {
        this.soundLibrary = new HashMap<>();
        this.masterVolume = 1.0f;
        this.musicVolume = 0.8f;
        this.sfxVolume = 0.9f;
    }

    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    public void registerSound(String name, String filePath) {
        soundLibrary.put(name, new AudioClip(name, filePath));
    }

    public void playSound(String name) {
        AudioClip clip = soundLibrary.get(name);
        if (clip != null) {
            clip.play(masterVolume * sfxVolume);
        }
    }

    public void playMusic(String name) {
        AudioClip clip = soundLibrary.get(name);
        if (clip != null) {
            if (currentMusic != null) {
                stopMusic();
            }
            currentMusic = name;
            clip.play(masterVolume * musicVolume);
            clip.setLooping(true);
        }
    }

    public void stopMusic() {
        if (currentMusic != null) {
            AudioClip clip = soundLibrary.get(currentMusic);
            if (clip != null) {
                clip.stop();
            }
            currentMusic = null;
        }
    }

    public void setMasterVolume(float volume) {
        this.masterVolume = Math.max(0, Math.min(1, volume));
    }

    public void setMusicVolume(float volume) {
        this.musicVolume = Math.max(0, Math.min(1, volume));
    }

    public void setSFXVolume(float volume) {
        this.sfxVolume = Math.max(0, Math.min(1, volume));
    }

    public float getMasterVolume() { return masterVolume; }
    public float getMusicVolume() { return musicVolume; }
    public float getSFXVolume() { return sfxVolume; }
}

class AudioClip {
    private String name;
    private String filePath;
    private boolean isLooping;
    private boolean isPlaying;

    public AudioClip(String name, String filePath) {
        this.name = name;
        this.filePath = filePath;
        this.isLooping = false;
        this.isPlaying = false;
    }

    public void play(float volume) {
        isPlaying = true;

    }

    public void stop() {
        isPlaying = false;
    }

    public void setLooping(boolean loop) {
        this.isLooping = loop;
    }

    public String getName() { return name; }
    public String getFilePath() { return filePath; }
    public boolean isPlaying() { return isPlaying; }
    public boolean isLooping() { return isLooping; }
}

