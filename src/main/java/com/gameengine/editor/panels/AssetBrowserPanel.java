package com.gameengine.editor.panels;

import com.gameengine.assets.AssetManager;
import com.gameengine.editor.GameEngineEditor;
import com.gameengine.render.Sprite;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AssetBrowserPanel {
    private static final Logger logger = LoggerFactory.getLogger(AssetBrowserPanel.class);

    private BorderPane panel;
    private GridPane assetGrid;
    private GameEngineEditor editor;

    public AssetBrowserPanel(GameEngineEditor editor) {
        this.editor = editor;
        panel = new BorderPane();
        setupPanel();
    }

    private void setupPanel() {
        Label titleLabel = new Label("Asset Browser");
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold; -fx-padding: 5;");

        assetGrid = new GridPane();
        assetGrid.setHgap(10);
        assetGrid.setVgap(10);
        assetGrid.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(assetGrid);
        scrollPane.setFitToWidth(true);

        panel.setTop(titleLabel);
        panel.setCenter(scrollPane);
    }

    public BorderPane getPanel() {
        return panel;
    }

    public void update(AssetManager assetManager) {
        assetGrid.getChildren().clear();

        int column = 0;
        int row = 0;

        for (Sprite sprite : assetManager.getAllSprites()) {
            VBox assetBox = createAssetBox(sprite);
            assetGrid.add(assetBox, column, row);

            column++;
            if (column >= 3) {
                column = 0;
                row++;
            }
        }
    }

    private VBox createAssetBox(Sprite sprite) {
        VBox box = new VBox(5);
        box.setPadding(new Insets(5));
        box.setStyle("-fx-border-color: #ccc; -fx-border-width: 1;");

        Image image = sprite.getImage();
        ImageView thumbnail = new ImageView(image);
        thumbnail.setFitWidth(80);
        thumbnail.setFitHeight(80);
        thumbnail.setPreserveRatio(true);

        Label nameLabel = new Label(sprite.getFilePath());
        nameLabel.setWrapText(true);
        nameLabel.setStyle("-fx-font-size: 10;");

        box.getChildren().addAll(thumbnail, nameLabel);
        box.setStyle("-fx-cursor: hand;");

        box.setOnDragDetected(event -> {

        });

        return box;
    }
}

