package com.gameengine.ui;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class Button extends Component {
    private String label;
    private float width;
    private float height;
    private Color color;
    private Color hoverColor;
    private boolean isHovered;
    private Runnable onClickAction;

    public Button(GameObject gameObject, String label, float width, float height) {
        super(gameObject);
        this.label = label;
        this.width = width;
        this.height = height;
        this.color = new Color(100, 100, 200);
        this.hoverColor = new Color(150, 150, 255);
        this.isHovered = false;
    }

    public void onClick() {
        if (onClickAction != null) {
            onClickAction.run();
        }
    }

    public void setOnClick(Runnable action) { this.onClickAction = action; }
    public void setLabel(String label) { this.label = label; }
    public void setHovered(boolean hovered) { this.isHovered = hovered; }

    public String getLabel() { return label; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
    public Color getColor() { return isHovered ? hoverColor : color; }
    public boolean isHovered() { return isHovered; }

    @Override
    public String getComponentType() {
        return "Button";
    }

    @Override
    public Map<String, Object> serialize() {
        Map<String, Object> data = new HashMap<>();
        data.put("label", label);
        data.put("width", width);
        data.put("height", height);
        return data;
    }
}

