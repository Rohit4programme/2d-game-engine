package com.gameengine.render;

import java.awt.Color;
import java.util.*;

public class LightingSystem {

    public static class Light {
        public float x, y;
        public float radius;
        public Color color;
        public float intensity;
        public boolean enabled;

        public Light(float x, float y, float radius, Color color) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.color = color;
            this.intensity = 1.0f;
            this.enabled = true;
        }

        public float getInfluenceAt(float px, float py) {
            if (!enabled) return 0;

            float dx = px - x;
            float dy = py - y;
            float distance = (float)Math.sqrt(dx * dx + dy * dy);

            if (distance > radius) return 0;

            return intensity * (1.0f - (distance / radius));
        }
    }

    private List<Light> lights;
    private Color ambientLight;

    public LightingSystem() {
        this.lights = new ArrayList<>();
        this.ambientLight = new Color(100, 100, 100);
    }

    public Light addLight(float x, float y, float radius, Color color) {
        Light light = new Light(x, y, radius, color);
        lights.add(light);
        return light;
    }

    public void removeLight(Light light) {
        lights.remove(light);
    }

    public void setAmbientLight(Color color) {
        this.ambientLight = color;
    }

    public Color getLightColorAt(float x, float y) {
        float r = ambientLight.getRed();
        float g = ambientLight.getGreen();
        float b = ambientLight.getBlue();

        for (Light light : lights) {
            float influence = light.getInfluenceAt(x, y);
            if (influence > 0) {
                r += light.color.getRed() * influence * 0.5f;
                g += light.color.getGreen() * influence * 0.5f;
                b += light.color.getBlue() * influence * 0.5f;
            }
        }

        r = Math.min(255, r);
        g = Math.min(255, g);
        b = Math.min(255, b);

        return new Color((int)r, (int)g, (int)b);
    }

    public List<Light> getLights() { return new ArrayList<>(lights); }
    public Color getAmbientLight() { return ambientLight; }
    public int getLightCount() { return lights.size(); }
}

