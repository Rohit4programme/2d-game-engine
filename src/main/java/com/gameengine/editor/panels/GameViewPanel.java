package com.gameengine.editor.panels;

import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GameViewPanel {
    private static final Logger logger = LoggerFactory.getLogger(GameViewPanel.class);

    private BorderPane panel;
    private Canvas gameCanvas;

    public GameViewPanel(Canvas gameCanvas) {
        this.gameCanvas = gameCanvas;
        panel = new BorderPane();
        setupPanel();
    }

    private void setupPanel() {
        Label titleLabel = new Label("Game View");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        VBox container = new VBox();
        VBox.setVgrow(gameCanvas, Priority.ALWAYS);
        container.getChildren().add(gameCanvas);
        container.setStyle("-fx-background-color: #000000;");

        panel.setTop(titleLabel);
        panel.setCenter(container);
    }

    public BorderPane getPanel() {
        return panel;
    }

    public Canvas getGameCanvas() {
        return gameCanvas;
    }
}

