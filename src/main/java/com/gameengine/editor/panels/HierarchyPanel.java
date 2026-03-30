package com.gameengine.editor.panels;

import com.gameengine.core.GameObject;
import com.gameengine.core.Scene;
import com.gameengine.editor.GameEngineEditor;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HierarchyPanel {
    private static final Logger logger = LoggerFactory.getLogger(HierarchyPanel.class);

    private BorderPane panel;
    private TreeView<GameObject> hierarchyTree;
    private TreeItem<GameObject> rootItem;
    private GameEngineEditor editor;

    public HierarchyPanel(GameEngineEditor editor) {
        this.editor = editor;
        panel = new BorderPane();
        setupPanel();
    }

    private void setupPanel() {

        Label titleLabel = new Label("Hierarchy");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        HBox toolbar = new HBox(5);
        toolbar.setPadding(new javafx.geometry.Insets(5));
        toolbarStyle("-fx-background-color: #f5f5f5;");

        Button addButton = new Button("+");
        addButton.setStyle("-fx-font-size: 11;");
        addButton.setOnAction(e -> addGameObject());

        Button deleteButton = new Button("-");
        deleteButton.setStyle("-fx-font-size: 11;");
        deleteButton.setOnAction(e -> deleteGameObject());

        toolbar.getChildren().addAll(addButton, deleteButton);

        rootItem = new TreeItem<>(null);
        rootItem.setExpanded(true);

        hierarchyTree = new TreeView<>(rootItem);
        hierarchyTree.setCellFactory(tv -> new GameObjectTreeCell(editor));

        hierarchyTree.setOnMouseClicked(event -> {
            TreeItem<GameObject> selected = hierarchyTree.getSelectionModel().getSelectedItem();
            if (selected != null && selected.getValue() != null) {
                editor.selectGameObject(selected.getValue());
            }
        });

        VBox.setVgrow(hierarchyTree, Priority.ALWAYS);
        VBox content = new VBox();
        content.setStyle("-fx-border-color: #ccc; -fx-border-width: 0 1 0 0;");
        content.getChildren().addAll(toolbar, hierarchyTree);

        panel.setTop(titleLabel);
        panel.setCenter(content);
    }

    private void toolbarStyle(String style) {

    }

    public BorderPane getPanel() {
        return panel;
    }

    public void refresh(Scene scene) {
        rootItem.getChildren().clear();
        if (scene != null) {
            for (GameObject root : scene.getRootGameObjects()) {
                TreeItem<GameObject> item = createTreeItem(root);
                rootItem.getChildren().add(item);
            }
        }
    }

    public void update(Scene scene) {

    }

    private TreeItem<GameObject> createTreeItem(GameObject gameObject) {
        TreeItem<GameObject> item = new TreeItem<>(gameObject);

        for (GameObject child : gameObject.getChildren()) {
            item.getChildren().add(createTreeItem(child));
        }

        return item;
    }

    private void addGameObject() {
        Scene scene = editor.getEngine().getCurrentScene();
        if (scene == null) return;

        GameObject newObject = new GameObject("New GameObject");
        newObject.addComponent(new com.gameengine.core.components.Transform(newObject));

        GameObject parent = editor.getSelectedGameObject();
        if (parent != null && parent.getParent() == null) {
            parent.addChild(newObject);
        } else {
            scene.addGameObject(newObject);
        }

        refresh(scene);
        logger.info("GameObject created: " + newObject.getName());
    }

    private void deleteGameObject() {
        GameObject selected = editor.getSelectedGameObject();
        if (selected == null) return;

        Scene scene = editor.getEngine().getCurrentScene();
        if (scene != null && selected.getParent() == null) {
            scene.removeGameObject(selected);
        } else if (selected.getParent() != null) {
            selected.getParent().removeChild(selected);
        }

        refresh(scene);
        logger.info("GameObject deleted: " + selected.getName());
    }

    private static class GameObjectTreeCell extends TreeCell<GameObject> {
        private GameEngineEditor editor;

        GameObjectTreeCell(GameEngineEditor editor) {
            this.editor = editor;
        }

        @Override
        protected void updateItem(GameObject item, boolean empty) {
            super.updateItem(item, empty);

            if (empty || item == null) {
                setText(null);
                setGraphic(null);
            } else {
                setText(item.getName());
                setStyle("-fx-padding: 2;");
            }
        }
    }
}

