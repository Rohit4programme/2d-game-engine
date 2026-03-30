package com.gameengine.ui;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import java.awt.*;

public class TextRenderer extends Component {
    private String text;
    private Font font;
    private Color color;
    private float fontSize;
    private boolean visible;

    public TextRenderer(GameObject gameObject, String text) {
        super(gameObject);
        this.text = text;
        this.fontSize = 16;
        this.color = Color.WHITE;
        this.font = new Font("Arial", Font.PLAIN, (int)fontSize);
        this.visible = true;
    }

    public void setText(String text) { this.text = text; }
    public void setColor(Color color) { this.color = color; }
    public void setFontSize(float size) {
        this.fontSize = size;
        this.font = new Font(font.getName(), font.getStyle(), (int)size);
    }
    public void setVisible(boolean visible) { this.visible = visible; }

    public String getText() { return text; }
    public Color getColor() { return color; }
    public Font getFont() { return font; }
    public float getFontSize() { return fontSize; }
    public boolean isVisible() { return visible; }

    @Override
    public String getComponentType() {
        return "TextRenderer";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("text", text);
        data.put("fontSize", fontSize);
        data.put("visible", visible);
        return data;
    }
}

