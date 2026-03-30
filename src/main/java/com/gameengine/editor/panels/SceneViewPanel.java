package com.gameengine.editor.panels;

import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;
import com.gameengine.editor.GameEngineEditor;
import com.gameengine.render.components.SpriteRenderer;
import javafx.geometry.Insets;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SceneViewPanel {
    private static final Logger logger = LoggerFactory.getLogger(SceneViewPanel.class);

    private BorderPane panel;
    private Canvas sceneCanvas;
    private GameEngineEditor editor;
    private GameObject selectedObject;
    private float panX = 0;
    private float panY = 0;
    private float zoomLevel = 1.0f;
    private float gridSize = 32;
    private boolean showGrid = true;

    public SceneViewPanel(GameEngineEditor editor, Canvas gameCanvas) {
        this.editor = editor;
        this.sceneCanvas = gameCanvas;
        panel = new BorderPane();
        setupPanel();
    }

    private void setupPanel() {
        Label titleLabel = new Label("Scene View");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        VBox container = new VBox();
        container.getChildren().add(sceneCanvas);
        container.setStyle("-fx-background-color: #e0e0e0;");

        setupCanvasEvents();

        panel.setTop(titleLabel);
        panel.setCenter(container);
    }

    private void setupCanvasEvents() {
        sceneCanvas.setOnMouseClicked(event -> handleMouseClick(event));
        sceneCanvas.setOnMouseDragged(event -> handleMouseDrag(event));
        sceneCanvas.setOnScroll(event -> handleScroll(event));
    }

    private void handleMouseClick(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY) return;

        GameObject clickedObject = findGameObjectAtPosition(event.getX(), event.getY());
        if (clickedObject != null) {
            editor.selectGameObject(clickedObject);
            selectedObject = clickedObject;
        }
    }

    private void handleMouseDrag(MouseEvent event) {
        if (!event.isPrimaryButtonDown()) return;

        if (selectedObject != null) {
            Transform transform = selectedObject.getComponent(Transform.class);
            if (transform != null) {

                float newX = (float) event.getX() - panX;
                float newY = (float) event.getY() - panY;

                if (event.isShiftDown()) {

                    newX = Math.round(newX / gridSize) * gridSize;
                    newY = Math.round(newY / gridSize) * gridSize;
                }

                transform.setPosition(newX, newY);
            }
        }
    }

    private void handleScroll(javafx.scene.input.ScrollEvent event) {
        float zoomSpeed = 0.1f;
        if (event.getDeltaY() > 0) {
            zoomLevel += zoomSpeed;
        } else {
            zoomLevel = Math.max(0.1f, zoomLevel - zoomSpeed);
        }
        editor.getEngine().getRenderEngine().getCamera().setZoom(zoomLevel);
    }

    private GameObject findGameObjectAtPosition(double mouseX, double mouseY) {
        if (editor.getEngine().getCurrentScene() == null) return null;

        java.util.List<GameObject> allObjects = editor.getEngine().getCurrentScene().getAllGameObjects();
        
        allObjects.sort((a, b) -> {
            Transform tA = a.getComponent(Transform.class);
            Transform tB = b.getComponent(Transform.class);
            float zA = tA != null ? tA.getZ() : 0;
            float zB = tB != null ? tB.getZ() : 0;
            return Float.compare(zB, zA);
        });

        for (GameObject obj : allObjects) {
            if (obj.isActive()) {
                Transform transform = obj.getComponent(Transform.class);
                SpriteRenderer renderer = obj.getComponent(SpriteRenderer.class);

                if (transform != null && renderer != null && renderer.getSprite() != null) {
                    float x = transform.getX();
                    float y = transform.getY();
                    float width = renderer.getSprite().getWidth() * transform.getScaleX();
                    float height = renderer.getSprite().getHeight() * transform.getScaleY();

                    if (mouseX >= x && mouseX <= x + width &&
                        mouseY >= y && mouseY <= y + height) {
                        return obj;
                    }
                }
            }
        }

        return null;
    }

    public BorderPane getPanel() {
        return panel;
    }

    public void setSelectedObject(GameObject gameObject) {
        this.selectedObject = gameObject;
    }

    public float getGridSize() { return gridSize; }
    public void setGridSize(float size) { this.gridSize = size; }

    public boolean isShowGrid() { return showGrid; }
    public void setShowGrid(boolean show) { this.showGrid = show; }

    public float getZoomLevel() { return zoomLevel; }
    public void setZoomLevel(float zoom) { this.zoomLevel = zoom; }
}

