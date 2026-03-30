package com.gameengine.render.components;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;
import com.gameengine.render.Sprite;
import java.awt.Color;

public class SpriteRenderer extends Component {
    private Sprite sprite;
    private Color tintColor = Color.WHITE;
    private float opacity = 1.0f;
    private boolean flipX = false;
    private boolean flipY = false;

    public SpriteRenderer(GameObject gameObject) {
        super(gameObject);
    }

    public SpriteRenderer(GameObject gameObject, Sprite sprite) {
        super(gameObject);
        this.sprite = sprite;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public Color getTintColor() {
        return tintColor;
    }

    public void setTintColor(Color color) {
        this.tintColor = color;
    }

    public float getOpacity() {
        return opacity;
    }

    public void setOpacity(float opacity) {
        this.opacity = Math.max(0, Math.min(1, opacity));
    }

    public boolean isFlipX() {
        return flipX;
    }

    public void setFlipX(boolean flip) {
        this.flipX = flip;
    }

    public boolean isFlipY() {
        return flipY;
    }

    public void setFlipY(boolean flip) {
        this.flipY = flip;
    }

    @Override
    public String getComponentType() {
        return "SpriteRenderer";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        if (sprite != null) {
            data.put("sprite", sprite.getFilePath());
        }
        data.put("tintColor", tintColor.toString());
        data.put("opacity", opacity);
        data.put("flipX", flipX);
        data.put("flipY", flipY);
        return data;
    }
}

