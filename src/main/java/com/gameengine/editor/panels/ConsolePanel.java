package com.gameengine.editor.panels;

import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsolePanel {
    private static final Logger logger = LoggerFactory.getLogger(ConsolePanel.class);

    private BorderPane panel;
    private TextArea consoleOutput;
    private StringBuilder logBuffer;

    public ConsolePanel() {
        panel = new BorderPane();
        this.logBuffer = new StringBuilder();
        setupPanel();
    }

    private void setupPanel() {
        Label titleLabel = new Label("Console");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        consoleOutput = new TextArea();
        consoleOutput.setEditable(false);
        consoleOutput.setWrapText(true);
        consoleOutput.setStyle("-fx-font-family: monospace; -fx-font-size: 10;");

        VBox container = new VBox();
        VBox.setVgrow(consoleOutput, Priority.ALWAYS);
        container.getChildren().add(consoleOutput);
        container.setStyle("-fx-background-color: #1e1e1e;");

        panel.setTop(titleLabel);
        panel.setCenter(container);

        logBuffer.append("[Engine Started]\n");
        consoleOutput.setText(logBuffer.toString());
    }

    public BorderPane getPanel() {
        return panel;
    }

    public void addLog(String message) {
        logBuffer.append(message).append("\n");

        String[] lines = logBuffer.toString().split("\n");
        if (lines.length > 1000) {
            StringBuilder sb = new StringBuilder();
            for (int i = lines.length - 1000; i < lines.length; i++) {
                sb.append(lines[i]).append("\n");
            }
            logBuffer = sb;
        }

        consoleOutput.setText(logBuffer.toString());
        consoleOutput.setScrollTop(Double.MAX_VALUE);
    }

    public void clear() {
        logBuffer = new StringBuilder("[Console Cleared]\n");
        consoleOutput.clear();
    }
}

