package com.gameengine.editor.extensions;

import java.nio.file.*;
import java.util.*;

public class AssetPickerDialog {

    public enum AssetType { SPRITE, SOUND, MUSIC, PREFAB, SCENE, TEXTURE }

    public static class AssetInfo {
        public String name;
        public String path;
        public AssetType type;
        public long fileSize;
        public long modifiedTime;

        public AssetInfo(String name, String path, AssetType type) {
            this.name = name;
            this.path = path;
            this.type = type;
        }
    }

    private List<AssetInfo> availableAssets;
    private AssetType filterType;
    private String searchQuery;
    private AssetInfo selectedAsset;

    public AssetPickerDialog() {
        this.availableAssets = new ArrayList<>();
        this.searchQuery = "";
    }

    public void scanAssets(String assetsPath) {
        availableAssets.clear();

        try {
            Files.walk(Paths.get(assetsPath))
                .filter(Files::isRegularFile)
                .forEach(path -> {
                    String filename = path.getFileName().toString();
                    AssetType type = getAssetType(filename);
                    AssetInfo asset = new AssetInfo(filename, path.toString(), type);
                    availableAssets.add(asset);
                });
        } catch (Exception e) {
            System.err.println("Error scanning assets: " + e.getMessage());
        }
    }

    private AssetType getAssetType(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".png") || lower.endsWith(".jpg")) return AssetType.SPRITE;
        if (lower.endsWith(".wav") || lower.endsWith(".ogg")) return AssetType.SOUND;
        if (lower.endsWith(".mp3")) return AssetType.MUSIC;
        if (lower.endsWith(".prefab")) return AssetType.PREFAB;
        if (lower.endsWith(".scene")) return AssetType.SCENE;
        return AssetType.TEXTURE;
    }

    public List<AssetInfo> getFilteredAssets() {
        List<AssetInfo> filtered = new ArrayList<>();

        for (AssetInfo asset : availableAssets) {
            boolean typeMatch = (filterType == null || asset.type == filterType);
            boolean searchMatch = searchQuery.isEmpty() ||
                                 asset.name.toLowerCase().contains(searchQuery.toLowerCase());

            if (typeMatch && searchMatch) {
                filtered.add(asset);
            }
        }

        return filtered;
    }

    public void setFilterType(AssetType type) {
        this.filterType = type;
    }

    public void setSearchQuery(String query) {
        this.searchQuery = query;
    }

    public void selectAsset(AssetInfo asset) {
        this.selectedAsset = asset;
    }

    public AssetInfo getSelectedAsset() { return selectedAsset; }
    public List<AssetInfo> getAllAssets() { return new ArrayList<>(availableAssets); }
    public int getAssetCount() { return availableAssets.size(); }
}

