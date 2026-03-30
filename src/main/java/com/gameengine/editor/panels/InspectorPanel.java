package com.gameengine.editor.panels;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;
import com.gameengine.editor.GameEngineEditor;
import com.gameengine.physics.components.BoxCollider2D;
import com.gameengine.physics.components.CircleCollider2D;
import com.gameengine.physics.components.Rigidbody2D;
import com.gameengine.render.components.SpriteRenderer;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InspectorPanel {
    private static final Logger logger = LoggerFactory.getLogger(InspectorPanel.class);

    private BorderPane panel;
    private VBox contentBox;
    private GameEngineEditor editor;

    public InspectorPanel(GameEngineEditor editor) {
        this.editor = editor;
        panel = new BorderPane();
        setupPanel();
    }

    private void setupPanel() {
        Label titleLabel = new Label("Inspector");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        contentBox = new VBox(10);
        contentBox.setPadding(new Insets(10));
        contentBox.setStyle("-fx-border-color: #ccc; -fx-border-width: 0 0 0 1;");

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);

        panel.setTop(titleLabel);
        panel.setCenter(scrollPane);
    }

    public BorderPane getPanel() {
        return panel;
    }

    public void update(GameObject gameObject) {
        if (gameObject == null) {
            contentBox.getChildren().clear();
            return;
        }

        contentBox.getChildren().clear();

        HBox nameBox = new HBox(5);
        Label nameLabel = new Label("Name:");
        nameLabel.setPrefWidth(100);
        TextField nameField = new TextField(gameObject.getName());
        nameField.setOnAction(e -> gameObject.setName(nameField.getText()));
        nameBox.getChildren().addAll(nameLabel, nameField);
        contentBox.getChildren().add(nameBox);

        contentBox.getChildren().add(new Separator());

        for (Component component : gameObject.getAllComponents()) {
            addComponentSection(component);
            contentBox.getChildren().add(new Separator());
        }

        Button addComponentButton = new Button("Add Component");
        addComponentButton.setPrefWidth(Double.MAX_VALUE);
        addComponentButton.setOnAction(e -> showAddComponentMenu(gameObject));
        contentBox.getChildren().add(addComponentButton);
    }

    private void addComponentSection(Component component) {

        HBox titleBox = new HBox(10);
        titleBox.setPadding(new Insets(5));
        titleBox.setStyle("-fx-background-color: #e8e8e8;");

        Label componentLabel = new Label(component.getComponentType());
        componentLabel.setStyle("-fx-font-weight: bold;");

        Region spacer = new Region();
        javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        CheckBox enabledCheckBox = new CheckBox("Enabled");
        enabledCheckBox.setSelected(component.isEnabled());
        enabledCheckBox.setOnAction(e -> component.setEnabled(enabledCheckBox.isSelected()));

        Button removeButton = new Button("Remove");
        removeButton.setStyle("-fx-font-size: 10;");
        removeButton.setOnAction(e -> {
            GameObject obj = component.getGameObject();
            obj.removeComponent(component.getClass());
            update(obj);
        });

        titleBox.getChildren().addAll(componentLabel, spacer, enabledCheckBox, removeButton);
        contentBox.getChildren().add(titleBox);

        if (component instanceof Transform) {
            addTransformProperties((Transform) component);
        } else if (component instanceof SpriteRenderer) {
            addSpriteRendererProperties((SpriteRenderer) component);
        } else if (component instanceof BoxCollider2D) {
            addBoxCollider2DProperties((BoxCollider2D) component);
        } else if (component instanceof CircleCollider2D) {
            addCircleCollider2DProperties((CircleCollider2D) component);
        } else if (component instanceof Rigidbody2D) {
            addRigidbody2DProperties((Rigidbody2D) component);
        }
    }

    private void addTransformProperties(Transform transform) {
        GridPane grid = createPropertyGrid();

        addPropertyRow(grid, 0, "X", transform.getX(), value -> transform.setX((float) value));
        addPropertyRow(grid, 1, "Y", transform.getY(), value -> transform.setY((float) value));
        addPropertyRow(grid, 2, "Rotation", transform.getRotation(), value -> transform.setRotation((float) value));
        addPropertyRow(grid, 3, "Scale X", transform.getScaleX(), value -> transform.setScaleX((float) value));
        addPropertyRow(grid, 4, "Scale Y", transform.getScaleY(), value -> transform.setScaleY((float) value));

        contentBox.getChildren().add(grid);
    }

    private void addSpriteRendererProperties(SpriteRenderer renderer) {
        GridPane grid = createPropertyGrid();

        Label spriteLabel = new Label("Sprite: " + (renderer.getSprite() != null ? renderer.getSprite().getFilePath() : "None"));
        grid.add(new Label("Sprite:"), 0, 0);
        grid.add(spriteLabel, 1, 0);

        addPropertyRow(grid, 1, "Opacity", renderer.getOpacity(), value -> renderer.setOpacity((float) value));

        contentBox.getChildren().add(grid);
    }

    private void addBoxCollider2DProperties(BoxCollider2D collider) {
        GridPane grid = createPropertyGrid();

        addPropertyRow(grid, 0, "Offset X", collider.getOffsetX(), value -> collider.setOffset((float) value, collider.getOffsetY()));
        addPropertyRow(grid, 1, "Offset Y", collider.getOffsetY(), value -> collider.setOffset(collider.getOffsetX(), (float) value));
        addPropertyRow(grid, 2, "Width", collider.getWidth(), value -> collider.setSize((float) value, collider.getHeight()));
        addPropertyRow(grid, 3, "Height", collider.getHeight(), value -> collider.setSize(collider.getWidth(), (float) value));

        contentBox.getChildren().add(grid);
    }

    private void addCircleCollider2DProperties(CircleCollider2D collider) {
        GridPane grid = createPropertyGrid();

        addPropertyRow(grid, 0, "Offset X", collider.getOffsetX(), value -> collider.setOffset((float) value, collider.getOffsetY()));
        addPropertyRow(grid, 1, "Offset Y", collider.getOffsetY(), value -> collider.setOffset(collider.getOffsetX(), (float) value));
        addPropertyRow(grid, 2, "Radius", collider.getRadius(), value -> collider.setRadius((float) value));

        contentBox.getChildren().add(grid);
    }

    private void addRigidbody2DProperties(Rigidbody2D rigidbody) {
        GridPane grid = createPropertyGrid();

        addPropertyRow(grid, 0, "Mass", rigidbody.getMass(), value -> rigidbody.setMass((float) value));
        addPropertyRow(grid, 1, "Drag", rigidbody.getDrag(), value -> rigidbody.setDrag((float) value));
        addPropertyRow(grid, 2, "Gravity Scale", rigidbody.getGravityScale(), value -> rigidbody.setGravityScale((float) value));

        contentBox.getChildren().add(grid);
    }

    private GridPane createPropertyGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(5);
        grid.setPadding(new Insets(5));
        return grid;
    }

    private void addPropertyRow(GridPane grid, int row, String label, double value, PropertySetter setter) {
        Label labelControl = new Label(label);
        labelControl.setPrefWidth(100);

        Spinner<Double> spinner = new Spinner<>(new SpinnerValueFactory.DoubleSpinnerValueFactory(-10000, 10000, value, 1));
        spinner.setPrefWidth(100);
        spinner.setOnMouseReleased(e -> setter.set(spinner.getValue()));
        spinner.valueProperty().addListener((obs, old, newVal) -> setter.set(newVal));

        grid.add(labelControl, 0, row);
        grid.add(spinner, 1, row);
    }

    private void showAddComponentMenu(GameObject gameObject) {
        ContextMenu menu = new ContextMenu();

        MenuItem addTransform = new MenuItem("Transform");
        addTransform.setOnAction(e -> {
            if (!gameObject.hasComponent(Transform.class)) {
                gameObject.addComponent(new Transform(gameObject));
                update(gameObject);
            }
        });

        MenuItem addSpriteRenderer = new MenuItem("Sprite Renderer");
        addSpriteRenderer.setOnAction(e -> {
            if (!gameObject.hasComponent(SpriteRenderer.class)) {
                gameObject.addComponent(new SpriteRenderer(gameObject));
                update(gameObject);
            }
        });

        MenuItem addBoxCollider = new MenuItem("Box Collider 2D");
        addBoxCollider.setOnAction(e -> {
            if (!gameObject.hasComponent(BoxCollider2D.class)) {
                gameObject.addComponent(new BoxCollider2D(gameObject));
                update(gameObject);
            }
        });

        MenuItem addCircleCollider = new MenuItem("Circle Collider 2D");
        addCircleCollider.setOnAction(e -> {
            if (!gameObject.hasComponent(CircleCollider2D.class)) {
                gameObject.addComponent(new CircleCollider2D(gameObject));
                update(gameObject);
            }
        });

        MenuItem addRigidbody = new MenuItem("Rigidbody 2D");
        addRigidbody.setOnAction(e -> {
            if (!gameObject.hasComponent(Rigidbody2D.class)) {
                gameObject.addComponent(new Rigidbody2D(gameObject));
                update(gameObject);
            }
        });

        menu.getItems().addAll(addSpriteRenderer, addBoxCollider, addCircleCollider, addRigidbody);
        menu.show(contentBox.getScene().getWindow(), contentBox.localToScreen(0, 0).getX(), contentBox.localToScreen(0, 0).getY());
    }

    @FunctionalInterface
    private interface PropertySetter {
        void set(double value);
    }
}

