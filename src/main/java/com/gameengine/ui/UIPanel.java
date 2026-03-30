package com.gameengine.ui;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UIPanel extends Component {
    private Color backgroundColor;
    private float width;
    private float height;
    private boolean isVisible;
    private List<Component> uiElements;

    public UIPanel(GameObject gameObject, float width, float height) {
        super(gameObject);
        this.width = width;
        this.height = height;
        this.backgroundColor = new Color(50, 50, 50, 200);
        this.isVisible = true;
        this.uiElements = new ArrayList<>();
    }

    public void addUIElement(Component element) {
        uiElements.add(element);
    }

    public void setBackgroundColor(Color color) { this.backgroundColor = color; }
    public void setSize(float width, float height) {
        this.width = width;
        this.height = height;
    }
    public void setVisible(boolean visible) { this.isVisible = visible; }

    public Color getBackgroundColor() { return backgroundColor; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
    public boolean isVisible() { return isVisible; }
    public List<Component> getUIElements() { return uiElements; }

    @Override
    public String getComponentType() {
        return "UIPanel";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("width", width);
        data.put("height", height);
        data.put("visible", isVisible);
        return data;
    }
}

