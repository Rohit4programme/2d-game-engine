package com.gameengine.render;

import java.util.*;

public class PostProcessor {

    public enum EffectType { BLOOM, BLUR, GRAYSCALE, SEPIA, VIGNETTE, CHROMATIC_ABERRATION }

    public static class PostEffect {
        public EffectType type;
        public float intensity;
        public boolean enabled;

        public PostEffect(EffectType type, float intensity) {
            this.type = type;
            this.intensity = Math.max(0, Math.min(1, intensity));
            this.enabled = true;
        }
    }

    private List<PostEffect> effects;
    private boolean allEffectsEnabled;

    public PostProcessor() {
        this.effects = new ArrayList<>();
        this.allEffectsEnabled = true;
    }

    public void addEffect(EffectType type, float intensity) {
        effects.add(new PostEffect(type, intensity));
    }

    public void removeEffect(EffectType type) {
        effects.removeIf(e -> e.type == type);
    }

    public void setEffectIntensity(EffectType type, float intensity) {
        for (PostEffect effect : effects) {
            if (effect.type == type) {
                effect.intensity = Math.max(0, Math.min(1, intensity));
                break;
            }
        }
    }

    public void toggleEffect(EffectType type) {
        for (PostEffect effect : effects) {
            if (effect.type == type) {
                effect.enabled = !effect.enabled;
                break;
            }
        }
    }

    public void applyEffects() {
        if (!allEffectsEnabled) return;

        for (PostEffect effect : effects) {
            if (!effect.enabled) continue;

            switch (effect.type) {
                case BLOOM:

                    break;
                case BLUR:

                    break;
                case GRAYSCALE:

                    break;
                case SEPIA:

                    break;
                case VIGNETTE:

                    break;
                case CHROMATIC_ABERRATION:

                    break;
            }
        }
    }

    public List<PostEffect> getEffects() { return new ArrayList<>(effects); }
    public void setAllEffectsEnabled(boolean enabled) { this.allEffectsEnabled = enabled; }
    public boolean areEffectsEnabled() { return allEffectsEnabled; }
    public int getEffectCount() { return effects.size(); }
}

