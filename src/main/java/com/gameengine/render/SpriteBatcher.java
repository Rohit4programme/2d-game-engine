package com.gameengine.render;

import java.util.*;

public class SpriteBatcher {

    public static class SpriteBatch {
        public String textureId;
        public List<SpriteData> sprites;

        public SpriteBatch(String textureId) {
            this.textureId = textureId;
            this.sprites = new ArrayList<>();
        }

        public void addSprite(SpriteData sprite) {
            sprites.add(sprite);
        }

        public void clear() {
            sprites.clear();
        }
    }

    public static class SpriteData {
        public float x, y;
        public float width, height;
        public float rotation;
        public float scaleX, scaleY;
        public float alpha;
        public int color;

        public SpriteData(float x, float y, float w, float h) {
            this.x = x;
            this.y = y;
            this.width = w;
            this.height = h;
            this.rotation = 0;
            this.scaleX = 1;
            this.scaleY = 1;
            this.alpha = 1;
            this.color = 0xFFFFFF;
        }
    }

    private Map<String, SpriteBatch> batches;
    private int batchCount;

    public SpriteBatcher() {
        this.batches = new HashMap<>();
        this.batchCount = 0;
    }

    public void addSprite(String textureId, float x, float y, float width, float height) {
        SpriteBatch batch = batches.computeIfAbsent(textureId, k -> new SpriteBatch(textureId));
        batch.addSprite(new SpriteData(x, y, width, height));
        batchCount++;
    }

    public void flush() {
        for (SpriteBatch batch : batches.values()) {

            batch.clear();
        }
        batchCount = 0;
    }

    public int getSpritesInBatch(String textureId) {
        SpriteBatch batch = batches.get(textureId);
        return batch != null ? batch.sprites.size() : 0;
    }

    public int getTotalBatches() { return batches.size(); }
    public int getTotalSprites() { return batchCount; }
    public Map<String, SpriteBatch> getBatches() { return batches; }

    public void clear() {
        batches.clear();
        batchCount = 0;
    }
}

