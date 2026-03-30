package com.gameengine.render;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;

public class RenderCanvas {
    private Canvas canvas;
    private GraphicsContext gc;

    public RenderCanvas(Canvas canvas) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public float getWidth() {
        return (float) canvas.getWidth();
    }

    public float getHeight() {
        return (float) canvas.getHeight();
    }

    public void clear() {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    public void drawSprite(Image image, float x, float y, float width, float height,
                          float rotation, Color tint, float opacity, boolean flipX, boolean flipY) {
        if (image == null) return;

        gc.save();
        gc.setGlobalAlpha(opacity);

        if (!tint.equals(Color.WHITE)) {

            gc.setFill(tint);
            gc.setGlobalAlpha(opacity * 0.3);
            gc.fillRect(x, y, width, height);
            gc.setGlobalAlpha(opacity);
        }

        if (rotation != 0) {
            gc.translate(x + width / 2, y + height / 2);
            gc.rotate(rotation);
            gc.translate(-(x + width / 2), -(y + height / 2));
        }

        if (flipX || flipY) {
            double pivotX = x + width / 2;
            double pivotY = y + height / 2;
            if (flipX) {
                gc.scale(-1, 1);
                gc.drawImage(image, -x - width, y, width, height);
            } else if (flipY) {
                gc.scale(1, -1);
                gc.drawImage(image, x, -y - height, width, height);
            } else {
                gc.scale(-1, -1);
                gc.drawImage(image, -x - width, -y - height, width, height);
            }
        } else {
            gc.drawImage(image, x, y, width, height);
        }

        gc.restore();
    }

    public void drawRectangle(float x, float y, float width, float height, float lineWidth, Color color, boolean filled) {
        gc.setStroke(color);
        gc.setLineWidth(lineWidth);

        if (filled) {
            gc.setFill(color);
            gc.fillRect(x, y, width, height);
        } else {
            gc.strokeRect(x, y, width, height);
        }
    }

    public void drawCircle(float x, float y, float radius, float lineWidth, Color color, boolean filled) {
        gc.setStroke(color);
        gc.setLineWidth(lineWidth);

        if (filled) {
            gc.setFill(color);
            gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        } else {
            gc.strokeOval(x - radius, y - radius, radius * 2, radius * 2);
        }
    }

    public void drawText(String text, float x, float y, Color color, float fontSize) {
        gc.setFill(color);
        gc.setFont(new javafx.scene.text.Font(fontSize));
        gc.fillText(text, x, y);
    }

    public void drawGrid(int gridSize, Camera2D camera) {
        gc.setStroke(Color.gray(0.8));
        gc.setLineWidth(1);

        float startX = (float) Math.floor(camera.getX() / gridSize) * gridSize;
        float endX = startX + camera.getWidth() + gridSize;
        float startY = (float) Math.floor(camera.getY() / gridSize) * gridSize;
        float endY = startY + camera.getHeight() + gridSize;

        for (float x = startX; x < endX; x += gridSize) {
            float screenX = x - camera.getX();
            gc.strokeLine(screenX, 0, screenX, canvas.getHeight());
        }

        for (float y = startY; y < endY; y += gridSize) {
            float screenY = y - camera.getY();
            gc.strokeLine(0, screenY, canvas.getWidth(), screenY);
        }
    }

    public void render() {

    }
}

