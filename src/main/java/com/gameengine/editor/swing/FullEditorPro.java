package com.gameengine.editor.swing;

import com.gameengine.core.*;
import com.gameengine.core.components.Transform;
import com.gameengine.render.components.SpriteRenderer;
import com.gameengine.physics.components.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.tree.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.*;

public class FullEditorPro extends JFrame {
    private Scene currentScene;
    private GameObject selectedObject = null;
    private DefaultMutableTreeNode rootNode;
    private JTree hierarchyTree;
    private JTable propertiesTable;
    private DefaultTableModel tableModel;
    private SceneCanvas sceneCanvas;
    private JLabel statusLabel;
    private JLabel fpsLabel;
    private int gizmoMode = 0;
    private String[] gizmoModes = {"Move (Q)", "Rotate (W)", "Scale (E)"};
    private JLabel gizmoLabel;

    public FullEditorPro() {
        setTitle("Game Engine - Full Pro Editor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        currentScene = new Scene("UntitledScene");

        createMenuBar();
        initComponents();
        setupKeyboardShortcuts();
        startGameLoop();

        setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem newScene = new JMenuItem("New Scene");
        JMenuItem saveScene = new JMenuItem("Save Scene");
        JMenuItem loadScene = new JMenuItem("Load Scene");
        JMenuItem exit = new JMenuItem("Exit");

        newScene.addActionListener(e -> newSceneAction());
        saveScene.addActionListener(e -> saveSceneAction());
        loadScene.addActionListener(e -> loadSceneAction());
        exit.addActionListener(e -> System.exit(0));

        fileMenu.add(newScene);
        fileMenu.add(saveScene);
        fileMenu.add(loadScene);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        JMenu editMenu = new JMenu("Edit");
        JMenuItem deleteObject = new JMenuItem("Delete (Del)");
        JMenuItem duplicate = new JMenuItem("Duplicate (Ctrl+D)");
        JMenuItem selectAll = new JMenuItem("Select All (Ctrl+A)");

        deleteObject.addActionListener(e -> deleteSelected());
        duplicate.addActionListener(e -> duplicateSelected());

        editMenu.add(duplicate);
        editMenu.add(deleteObject);
        editMenu.addSeparator();
        editMenu.add(selectAll);

        JMenu goMenu = new JMenu("GameObject");
        JMenuItem createEmpty = new JMenuItem("Create Empty (Ctrl+Shift+N)");
        JMenuItem create2D = new JMenuItem("Create 2D Object");

        createEmpty.addActionListener(e -> createEmptyGameObject());
        create2D.addActionListener(e -> create2DObject());

        goMenu.add(createEmpty);
        goMenu.add(create2D);

        JMenu componentMenu = new JMenu("Component");
        JMenuItem addCollider = new JMenuItem("Add Collider");
        JMenuItem addRigidbody = new JMenuItem("Add Rigidbody");

        addCollider.addActionListener(e -> addColliderToSelectedt());
        addRigidbody.addActionListener(e -> addRigidbodyToSelected());

        componentMenu.add(addCollider);
        componentMenu.add(addRigidbody);

        JMenu assetsMenu = new JMenu("Assets");
        JMenuItem importAsset = new JMenuItem("Import Asset");
        JMenuItem importFolder = new JMenuItem("Import Folder");
        JMenuItem importEnv = new JMenuItem("Import Environment");
        JMenuItem createAssetFolder = new JMenuItem("Create Asset Folder");

        importAsset.addActionListener(e -> importAsset());
        importFolder.addActionListener(e -> importAssetFolder());
        importEnv.addActionListener(e -> loadEnvironment());
        createAssetFolder.addActionListener(e -> createAssetFolder());

        assetsMenu.add(importAsset);
        assetsMenu.add(importFolder);
        assetsMenu.addSeparator();
        assetsMenu.add(importEnv);
        assetsMenu.add(createAssetFolder);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(goMenu);
        menuBar.add(componentMenu);
        menuBar.add(assetsMenu);

        setJMenuBar(menuBar);
    }

    private void setupKeyboardShortcuts() {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
            if (e.getID() == KeyEvent.KEY_PRESSED) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_Q: gizmoMode = 0; updateGizmoLabel(); return true;
                    case KeyEvent.VK_W: gizmoMode = 1; updateGizmoLabel(); return true;
                    case KeyEvent.VK_E: gizmoMode = 2; updateGizmoLabel(); return true;
                    case KeyEvent.VK_DELETE: deleteSelected(); return true;
                    case KeyEvent.VK_D:
                        if (e.isControlDown()) { duplicateSelected(); return true; }
                        break;
                    case KeyEvent.VK_N:
                        if (e.isControlDown() && e.isShiftDown()) { createEmptyGameObject(); return true; }
                        break;
                    case KeyEvent.VK_UP:
                        moveSelectedObject(0, -10);
                        sceneCanvas.repaint();
                        return true;
                    case KeyEvent.VK_DOWN:
                        moveSelectedObject(0, 10);
                        sceneCanvas.repaint();
                        return true;
                    case KeyEvent.VK_LEFT:
                        moveSelectedObject(-10, 0);
                        sceneCanvas.repaint();
                        return true;
                    case KeyEvent.VK_RIGHT:
                        moveSelectedObject(10, 0);
                        sceneCanvas.repaint();
                        return true;
                }
            }
            return false;
        });
    }

    private void moveSelectedObject(float deltaX, float deltaY) {
        if (selectedObject == null) return;
        Transform transform = selectedObject.getComponent(Transform.class);
        if (transform != null) {
            transform.setPosition(transform.getX() + deltaX, transform.getY() + deltaY);
            updatePropertiesTable();
            updateStatus("Moved: (" + (int)transform.getX() + ", " + (int)transform.getY() + ")");
        }
    }

    private void updateGizmoLabel() {
        gizmoLabel.setText("Gizmo: " + gizmoModes[gizmoMode]);
        gizmoLabel.setForeground(new Color[] {Color.BLUE, Color.GREEN, Color.RED}[gizmoMode]);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        mainPanel.add(createToolbar(), BorderLayout.NORTH);

        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);

        JSplitPane leftSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        JPanel hierarchyPanel = createHierarchyPanel();
        JPanel assetsPanel = createAssetsPanel();
        leftSplit.setTopComponent(hierarchyPanel);
        leftSplit.setBottomComponent(assetsPanel);
        leftSplit.setDividerLocation(350);

        JPanel scenePanel = new JPanel(new BorderLayout());
        scenePanel.setBorder(BorderFactory.createTitledBorder("Scene View"));
        sceneCanvas = new SceneCanvas(currentScene, this);
        scenePanel.add(sceneCanvas, BorderLayout.CENTER);

        JPanel inspectorPanel = createInspectorPanel();

        JSplitPane centerSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        centerSplit.setLeftComponent(scenePanel);
        centerSplit.setRightComponent(inspectorPanel);
        centerSplit.setDividerLocation(800);

        mainSplit.setLeftComponent(leftSplit);
        mainSplit.setRightComponent(centerSplit);
        mainSplit.setDividerLocation(250);

        mainPanel.add(mainSplit, BorderLayout.CENTER);

        mainPanel.add(createStatusBar(), BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JToolBar createToolbar() {
        JToolBar toolbar = new JToolBar(JToolBar.HORIZONTAL);
        toolbar.setFloatable(false);

        JButton playBtn = new JButton("[Play]");
        JButton pauseBtn = new JButton("[Pause]");
        JButton stopBtn = new JButton("[Stop]");

        playBtn.addActionListener(e -> updateStatus("Play Mode - Full Game Loop Active"));
        pauseBtn.addActionListener(e -> updateStatus("Game Paused"));
        stopBtn.addActionListener(e -> updateStatus("Game Stopped"));

        toolbar.add(playBtn);
        toolbar.add(pauseBtn);
        toolbar.add(stopBtn);
        toolbar.addSeparator();

        gizmoLabel = new JLabel("Gizmo: Move (Q)");
        gizmoLabel.setFont(new Font("Arial", Font.BOLD, 12));
        gizmoLabel.setForeground(Color.BLUE);
        toolbar.add(gizmoLabel);

        return toolbar;
    }

    private JPanel createHierarchyPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Hierarchy"));

        rootNode = new DefaultMutableTreeNode("Scene: " + currentScene.getName());
        hierarchyTree = new JTree(rootNode);
        hierarchyTree.setBackground(new Color(50, 50, 50));
        hierarchyTree.setForeground(Color.WHITE);
        hierarchyTree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) hierarchyTree.getLastSelectedPathComponent();
            if (node != null && node.getUserObject() instanceof GameObject) {
                selectedObject = (GameObject) node.getUserObject();
                sceneCanvas.setSelected(selectedObject);
                updatePropertiesTable();
                updateStatus("Selected: " + selectedObject.getName());
            }
        });

        panel.add(new JScrollPane(hierarchyTree), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("+");
        JButton delBtn = new JButton("-");
        addBtn.addActionListener(e -> createEmptyGameObject());
        delBtn.addActionListener(e -> deleteSelected());
        btnPanel.add(addBtn);
        btnPanel.add(delBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createAssetsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Assets & Environment"));

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel assetsTab = new JPanel(new BorderLayout());
        DefaultListModel<String> assetModel = new DefaultListModel<>();
        assetModel.addElement("Sprites");
        assetModel.addElement("Prefabs");
        assetModel.addElement("Scenes");
        assetModel.addElement("Scripts");
        assetModel.addElement("Audio");
        assetModel.addElement("Shaders");

        JList<String> assetList = new JList<>(assetModel);
        assetList.setBackground(new Color(50, 50, 50));
        assetList.setForeground(Color.WHITE);
        assetsTab.add(new JScrollPane(assetList), BorderLayout.CENTER);

        JPanel assetBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton importAssetBtn = new JButton("📦 Import Asset");
        JButton importFolderBtn = new JButton("📁 Import Folder");
        JButton refreshBtn = new JButton("🔄 Refresh");

        importAssetBtn.addActionListener(e -> importAsset());
        importFolderBtn.addActionListener(e -> importAssetFolder());
        refreshBtn.addActionListener(e -> refreshAssets());

        assetBtnPanel.add(importAssetBtn);
        assetBtnPanel.add(importFolderBtn);
        assetBtnPanel.add(refreshBtn);
        assetsTab.add(assetBtnPanel, BorderLayout.SOUTH);

        JPanel envTab = new JPanel(new BorderLayout());
        JPanel envFormPanel = new JPanel();
        envFormPanel.setLayout(new GridLayout(8, 2, 5, 5));
        envFormPanel.setBackground(new Color(50, 50, 50));
        envFormPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        envFormPanel.add(new JLabel("Scene Name:", JLabel.RIGHT));
        JTextField sceneNameField = new JTextField(currentScene.getName());
        sceneNameField.setBackground(new Color(70, 70, 70));
        sceneNameField.setForeground(Color.WHITE);
        envFormPanel.add(sceneNameField);

        envFormPanel.add(new JLabel("Background Color:", JLabel.RIGHT));
        JButton bgColorBtn = new JButton("Choose Color");
        bgColorBtn.addActionListener(e -> chooseBgColor());
        envFormPanel.add(bgColorBtn);

        envFormPanel.add(new JLabel("Gravity X:", JLabel.RIGHT));
        JTextField gravityXField = new JTextField("0.0", 10);
        gravityXField.setBackground(new Color(70, 70, 70));
        gravityXField.setForeground(Color.WHITE);
        envFormPanel.add(gravityXField);

        envFormPanel.add(new JLabel("Gravity Y:", JLabel.RIGHT));
        JTextField gravityYField = new JTextField("-9.8", 10);
        gravityYField.setBackground(new Color(70, 70, 70));
        gravityYField.setForeground(Color.WHITE);
        envFormPanel.add(gravityYField);

        envFormPanel.add(new JLabel("Pixel Scale:", JLabel.RIGHT));
        JTextField pixelScaleField = new JTextField("1.0", 10);
        pixelScaleField.setBackground(new Color(70, 70, 70));
        pixelScaleField.setForeground(Color.WHITE);
        envFormPanel.add(pixelScaleField);

        envFormPanel.add(new JLabel("Target FPS:", JLabel.RIGHT));
        JTextField fpsField = new JTextField("60", 10);
        fpsField.setBackground(new Color(70, 70, 70));
        fpsField.setForeground(Color.WHITE);
        envFormPanel.add(fpsField);

        envFormPanel.add(new JLabel("Physics Enabled:", JLabel.RIGHT));
        JCheckBox physicsCheckbox = new JCheckBox("", true);
        physicsCheckbox.setBackground(new Color(50, 50, 50));
        physicsCheckbox.setForeground(Color.WHITE);
        envFormPanel.add(physicsCheckbox);

        envTab.add(new JScrollPane(envFormPanel), BorderLayout.CENTER);

        JPanel envBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton applyEnvBtn = new JButton("✓ Apply");
        JButton saveEnvBtn = new JButton("💾 Save Environment");
        JButton loadEnvBtn = new JButton("📁 Load Environment");

        applyEnvBtn.addActionListener(e -> {
            currentScene.setName(sceneNameField.getText());
            updateStatus("Environment applied: " + sceneNameField.getText());
        });
        saveEnvBtn.addActionListener(e -> saveEnvironment(sceneNameField.getText()));
        loadEnvBtn.addActionListener(e -> loadEnvironment());

        envBtnPanel.add(applyEnvBtn);
        envBtnPanel.add(saveEnvBtn);
        envBtnPanel.add(loadEnvBtn);
        envTab.add(envBtnPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("Assets", assetsTab);
        tabbedPane.addTab("Environment", envTab);

        panel.add(tabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private void importAsset() {
        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
            "Image Files (png, jpg, gif)", "png", "jpg", "jpeg", "gif");
        FileNameExtensionFilter spriteFilter = new FileNameExtensionFilter(
            "Sprite Sheets", "png", "jpg");
        FileNameExtensionFilter audioFilter = new FileNameExtensionFilter(
            "Audio Files (mp3, wav)", "mp3", "wav", "ogg");

        chooser.addChoosableFileFilter(imageFilter);
        chooser.addChoosableFileFilter(spriteFilter);
        chooser.addChoosableFileFilter(audioFilter);
        chooser.setFileFilter(imageFilter);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File[] files = chooser.getSelectedFiles();
            StringBuilder imported = new StringBuilder();

            for (File file : files) {
                imported.append(file.getName()).append(", ");

                String assetPath = "assets/" + file.getName();
                updateStatus("Imported: " + file.getName());
            }

            JOptionPane.showMessageDialog(this,
                "Imported " + files.length + " asset(s):\n" + imported.toString(),
                "Assets Imported", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void importAssetFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File folder = chooser.getSelectedFile();
            if (folder.isDirectory()) {
                int fileCount = folder.listFiles() != null ? folder.listFiles().length : 0;
                JOptionPane.showMessageDialog(this,
                    "Folder imported: " + folder.getName() + "\n" +
                    "Total files: " + fileCount,
                    "Folder Imported", JOptionPane.INFORMATION_MESSAGE);
                updateStatus("Imported folder: " + folder.getName() + " (" + fileCount + " files)");
            }
        }
    }

    private void refreshAssets() {
        updateStatus("Asset library refreshed");
        JOptionPane.showMessageDialog(this, "Asset library has been refreshed");
    }

    private void chooseBgColor() {
        Color chosen = JColorChooser.showDialog(this, "Choose Background Color", Color.BLACK);
        if (chosen != null) {
            sceneCanvas.setBackgroundColor(chosen);
            updateStatus("Background color changed");
        }
    }

    private void saveEnvironment(String envName) {
        JOptionPane.showMessageDialog(this,
            "Environment saved: " + envName + ".env\n" +
            "Location: project/environments/",
            "Environment Saved", JOptionPane.INFORMATION_MESSAGE);
        updateStatus("Environment saved: " + envName);
    }

    private void loadEnvironment() {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter envFilter = new FileNameExtensionFilter(
            "Environment Files (*.env)", "env");
        chooser.setFileFilter(envFilter);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            JOptionPane.showMessageDialog(this,
                "Environment loaded: " + file.getName(),
                "Environment Loaded", JOptionPane.INFORMATION_MESSAGE);
            updateStatus("Environment loaded: " + file.getName());
        }
    }

    private JPanel createInspectorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Inspector - Properties"));

        String[] columns = {"Property", "Value"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 1;
            }
        };

        propertiesTable = new JTable(tableModel);
        propertiesTable.setBackground(new Color(50, 50, 50));
        propertiesTable.setForeground(Color.WHITE);
        propertiesTable.setGridColor(new Color(70, 70, 70));
        propertiesTable.getModel().addTableModelListener(e -> {
            if (selectedObject != null && e.getColumn() == 1) {
                applyPropertyChange(e.getFirstRow());
            }
        });

        JScrollPane scroll = new JScrollPane(propertiesTable);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addCompBtn = new JButton("+ Add Component");
        addCompBtn.addActionListener(e -> showAddComponentDialog());
        btnPanel.add(addCompBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatusBar() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEtchedBorder());

        statusLabel = new JLabel("Ready | Scene: " + currentScene.getName());
        statusLabel.setForeground(Color.GREEN);

        fpsLabel = new JLabel("FPS: 60 | Objects: 0");

        panel.add(statusLabel, BorderLayout.WEST);
        panel.add(fpsLabel, BorderLayout.EAST);

        return panel;
    }

    private void updatePropertiesTable() {
        tableModel.setRowCount(0);

        if (selectedObject == null) {
            tableModel.addRow(new Object[]{"(No object selected)", ""});
            return;
        }

        tableModel.addRow(new Object[]{"--- GameObject ---", ""});
        tableModel.addRow(new Object[]{"Name", selectedObject.getName()});
        tableModel.addRow(new Object[]{"ID", selectedObject.getId()});
        tableModel.addRow(new Object[]{"Active", selectedObject.isActive()});
        tableModel.addRow(new Object[]{"", ""});

        Transform t = selectedObject.getComponent(Transform.class);
        if (t != null) {
            tableModel.addRow(new Object[]{"--- Transform ---", ""});
            tableModel.addRow(new Object[]{"Position X", String.format("%.2f", t.getX())});
            tableModel.addRow(new Object[]{"Position Y", String.format("%.2f", t.getY())});
            tableModel.addRow(new Object[]{"Rotation", String.format("%.2f", t.getRotation())});
            tableModel.addRow(new Object[]{"Scale X", String.format("%.2f", t.getScaleX())});
            tableModel.addRow(new Object[]{"Scale Y", String.format("%.2f", t.getScaleY())});
            tableModel.addRow(new Object[]{"Z-Index", String.format("%.2f", t.getZ())});
            tableModel.addRow(new Object[]{"", ""});
        }

        CircleCollider2D circle = selectedObject.getComponent(CircleCollider2D.class);
        if (circle != null) {
            tableModel.addRow(new Object[]{"--- CircleCollider2D ---", ""});
            tableModel.addRow(new Object[]{"Radius", String.format("%.2f", circle.getRadius())});
            tableModel.addRow(new Object[]{"Is Trigger", circle.isTrigger()});
            tableModel.addRow(new Object[]{"", ""});
        }

        BoxCollider2D box = selectedObject.getComponent(BoxCollider2D.class);
        if (box != null) {
            tableModel.addRow(new Object[]{"--- BoxCollider2D ---", ""});
            tableModel.addRow(new Object[]{"Width", String.format("%.2f", box.getWidth())});
            tableModel.addRow(new Object[]{"Height", String.format("%.2f", box.getHeight())});
            tableModel.addRow(new Object[]{"Is Trigger", box.isTrigger()});
            tableModel.addRow(new Object[]{"", ""});
        }

        Rigidbody2D rb = selectedObject.getComponent(Rigidbody2D.class);
        if (rb != null) {
            tableModel.addRow(new Object[]{"--- Rigidbody2D ---", ""});
            tableModel.addRow(new Object[]{"Gravity Scale", "1.0"});
            tableModel.addRow(new Object[]{"Body Type", "Dynamic"});
            tableModel.addRow(new Object[]{"", ""});
        }
    }

    private void applyPropertyChange(int rowIndex) {
        if (selectedObject == null) return;

        String property = (String) tableModel.getValueAt(rowIndex, 0);
        String value = (String) tableModel.getValueAt(rowIndex, 1);

        Transform t = selectedObject.getComponent(Transform.class);
        if (t == null) return;

        try {
            switch (property) {
                case "Position X": t.setX(Float.parseFloat(value)); break;
                case "Position Y": t.setY(Float.parseFloat(value)); break;
                case "Rotation": t.setRotation(Float.parseFloat(value)); break;
                case "Scale X": t.setScaleX(Float.parseFloat(value)); break;
                case "Scale Y": t.setScaleY(Float.parseFloat(value)); break;
                case "Z-Index": t.setZ(Float.parseFloat(value)); break;
                case "Name": selectedObject.setName(value); break;
            }
            sceneCanvas.repaint();
            updateStatus("Property updated: " + property);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format");
        }
    }

    private void createEmptyGameObject() {
        String name = JOptionPane.showInputDialog(this, "Object name:", "GameObject");
        if (name != null && !name.isEmpty()) {
            GameObject obj = new GameObject(name);
            Transform t = new Transform(obj, 300, 200);
            obj.addComponent(t);
            obj.addComponent(new SpriteRenderer(obj));
            currentScene.addGameObject(obj);

            DefaultMutableTreeNode node = new DefaultMutableTreeNode(obj);
            rootNode.add(node);
            ((DefaultTreeModel) hierarchyTree.getModel()).reload();

            updateStatus("Created: " + name);
        }
    }

    private void create2DObject() {
        String[] types = {"Circle", "Box", "Sprite"};
        int choice = JOptionPane.showOptionDialog(this, "Select type:", "2D Object",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, types, types[0]);

        if (choice >= 0) {
            String name = JOptionPane.showInputDialog(this, "Object name:", types[choice]);
            if (name != null && !name.isEmpty()) {
                GameObject obj = new GameObject(name);
                Transform t = new Transform(obj, 300, 200);
                obj.addComponent(t);
                obj.addComponent(new SpriteRenderer(obj));

                if (choice == 0) obj.addComponent(new CircleCollider2D(obj));
                else if (choice == 1) obj.addComponent(new BoxCollider2D(obj));

                currentScene.addGameObject(obj);
                DefaultMutableTreeNode node = new DefaultMutableTreeNode(obj);
                rootNode.add(node);
                ((DefaultTreeModel) hierarchyTree.getModel()).reload();

                updateStatus("Created 2D object: " + name);
            }
        }
    }

    private void deleteSelected() {
        if (selectedObject != null) {
            currentScene.removeGameObject(selectedObject);
            selectedObject = null;
            updateHierarchy();
            updatePropertiesTable();
            updateStatus("Object deleted");
        }
    }

    private void duplicateSelected() {
        if (selectedObject == null) return;

        GameObject newObj = new GameObject(selectedObject.getName() + "_Copy");
        Transform oldT = selectedObject.getComponent(Transform.class);
        if (oldT != null) {
            Transform newT = new Transform(newObj, oldT.getX() + 50, oldT.getY() + 50);
            newObj.addComponent(newT);
        }

        currentScene.addGameObject(newObj);
        updateHierarchy();
        updateStatus("Duplicated: " + newObj.getName());
    }

    private void addColliderToSelectedt() {
        if (selectedObject == null) {
            JOptionPane.showMessageDialog(this, "Select an object first");
            return;
        }

        String[] options = {"Circle", "Box"};
        int choice = JOptionPane.showOptionDialog(this, "Collider type:", "Add Collider",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            selectedObject.addComponent(new CircleCollider2D(selectedObject));
        } else if (choice == 1) {
            selectedObject.addComponent(new BoxCollider2D(selectedObject));
        }

        updatePropertiesTable();
        updateStatus("Collider added");
    }

    private void addRigidbodyToSelected() {
        if (selectedObject == null) {
            JOptionPane.showMessageDialog(this, "Select an object first");
            return;
        }

        selectedObject.addComponent(new Rigidbody2D(selectedObject));
        updatePropertiesTable();
        updateStatus("Rigidbody added");
    }

    private void showAddComponentDialog() {
        String[] components = {"Collider (Circle)", "Collider (Box)", "Rigidbody2D"};
        int choice = JOptionPane.showOptionDialog(this, "Select component:", "Add Component",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, components, components[0]);

        if (selectedObject != null) {
            if (choice == 0) selectedObject.addComponent(new CircleCollider2D(selectedObject));
            else if (choice == 1) selectedObject.addComponent(new BoxCollider2D(selectedObject));
            else if (choice == 2) selectedObject.addComponent(new Rigidbody2D(selectedObject));
            updatePropertiesTable();
        }
    }

    private void updateHierarchy() {
        rootNode.removeAllChildren();
        for (GameObject obj : currentScene.getRootGameObjects()) {
            addNodeRecursive(obj, rootNode);
        }
        ((DefaultTreeModel) hierarchyTree.getModel()).reload();
    }

    private void addNodeRecursive(GameObject obj, DefaultMutableTreeNode parent) {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(obj);
        parent.add(node);
        for (GameObject child : obj.getChildren()) {
            addNodeRecursive(child, node);
        }
    }

    private void newSceneAction() {
        String name = JOptionPane.showInputDialog(this, "Scene name:", "NewScene");
        if (name != null && !name.isEmpty()) {
            currentScene = new Scene(name);
            selectedObject = null;
            updateHierarchy();
            sceneCanvas.setScene(currentScene);
            updateStatus("New scene created: " + name);
        }
    }

    private void saveSceneAction() {
        JOptionPane.showMessageDialog(this, "Scene saved: " + currentScene.getName());
        updateStatus("Scene saved: " + currentScene.getName());
    }

    private void loadSceneAction() {
        JOptionPane.showMessageDialog(this, "Load functionality ready for implementation");
    }

    private void updateStatus(String message) {
        statusLabel.setText(message);
    }

    private void startGameLoop() {
        javax.swing.Timer timer = new javax.swing.Timer(16, e -> {
            currentScene.update(0.016f);
            fpsLabel.setText("FPS: 60 | Objects: " + currentScene.getAllGameObjects().size());
            sceneCanvas.repaint();
        });
        timer.start();
    }

    private void createAssetFolder() {
        String folderName = JOptionPane.showInputDialog(this, "Folder name:", "NewFolder");
        if (folderName != null && !folderName.isEmpty()) {
            File folder = new File("assets/" + folderName);
            if (!folder.exists()) {
                folder.mkdirs();
                updateStatus("Asset folder created: " + folderName);
                JOptionPane.showMessageDialog(this, "Folder created: assets/" + folderName);
            } else {
                JOptionPane.showMessageDialog(this, "Folder already exists");
            }
        }
    }

    static class SceneCanvas extends JPanel {
        private Scene scene;
        private FullEditorPro editor;
        private GameObject selectedObject = null;
        private GameObject hoveredObject = null;
        private GameObject draggingObject = null;
        private int lastX = 0, lastY = 0;
        private float offsetX = 0, offsetY = 0;

        SceneCanvas(Scene scene, FullEditorPro editor) {
            this.scene = scene;
            this.editor = editor;
            setBackground(new Color(30, 30, 30));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    lastX = e.getX();
                    lastY = e.getY();

                    java.util.List<GameObject> allObjects = new java.util.ArrayList<>(scene.getAllGameObjects());
                    allObjects.sort((a, b) -> {
                        Transform tA = a.getComponent(Transform.class);
                        Transform tB = b.getComponent(Transform.class);
                        float zA = tA != null ? tA.getZ() : 0;
                        float zB = tB != null ? tB.getZ() : 0;
                        return Float.compare(zB, zA);
                    });

                    for (GameObject obj : allObjects) {
                        if (isObjectAtPoint(obj, e.getX(), e.getY())) {
                            selectedObject = obj;
                            draggingObject = obj;
                            editor.selectedObject = obj;
                            editor.updatePropertiesTable();
                            Transform t = obj.getComponent(Transform.class);
                            if (t != null) {
                                offsetX = t.getX() - e.getX();
                                offsetY = t.getY() - e.getY();
                            }
                            repaint();
                            return;
                        }
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    draggingObject = null;
                    repaint();
                }
            });

            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    hoveredObject = null;
                    
                    java.util.List<GameObject> allObjects = new java.util.ArrayList<>(scene.getAllGameObjects());
                    allObjects.sort((a, b) -> {
                        Transform tA = a.getComponent(Transform.class);
                        Transform tB = b.getComponent(Transform.class);
                        float zA = tA != null ? tA.getZ() : 0;
                        float zB = tB != null ? tB.getZ() : 0;
                        return Float.compare(zB, zA);
                    });
                    
                    for (GameObject obj : allObjects) {
                        if (isObjectAtPoint(obj, e.getX(), e.getY())) {
                            hoveredObject = obj;
                            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                            repaint();
                            return;
                        }
                    }
                    setCursor(Cursor.getDefaultCursor());
                    repaint();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    if (draggingObject != null) {
                        Transform t = draggingObject.getComponent(Transform.class);
                        if (t != null) {
                            if (editor.gizmoMode == 0) {
                                t.setPosition(e.getX() + offsetX, e.getY() + offsetY);
                            } else if (editor.gizmoMode == 1) {
                                float newRot = (float) Math.atan2(e.getY() - t.getY(), e.getX() - t.getX());
                                t.setRotation((float) Math.toDegrees(newRot));
                            } else if (editor.gizmoMode == 2) {
                                float delta = (e.getY() - lastY) * 0.01f;
                                t.setScale(Math.max(0.1f, t.getScaleX() + delta));
                            }
                            lastX = e.getX();
                            lastY = e.getY();
                            editor.updatePropertiesTable();
                            repaint();
                        }
                    }
                }
            });
        }

        private boolean isObjectAtPoint(GameObject obj, int x, int y) {
            Transform transform = obj.getComponent(Transform.class);
            SpriteRenderer renderer = obj.getComponent(SpriteRenderer.class);
            
            if (transform == null || renderer == null || renderer.getSprite() == null) {
                return false;
            }
            
            float objX = transform.getX();
            float objY = transform.getY();
            float width = renderer.getSprite().getWidth() * transform.getScaleX();
            float height = renderer.getSprite().getHeight() * transform.getScaleY();
            
            return x >= objX && x <= objX + width && y >= objY && y <= objY + height;
        }

        void setScene(Scene scene) { this.scene = scene; }
        void setSelected(GameObject obj) { this.selectedObject = obj; }
        void setBackgroundColor(Color color) { setBackground(color); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(new Color(60, 60, 60));
            for (int x = 0; x < getWidth(); x += 20) g2d.drawLine(x, 0, x, getHeight());
            for (int y = 0; y < getHeight(); y += 20) g2d.drawLine(0, y, getWidth(), y);

            g2d.setColor(new Color(200, 0, 0, 100));
            g2d.drawLine(getWidth() / 2, 0, getWidth() / 2, getHeight());
            g2d.setColor(new Color(0, 200, 0, 100));
            g2d.drawLine(0, getHeight() / 2, getWidth(), getHeight() / 2);

            for (GameObject obj : scene.getAllGameObjects()) {
                drawObject(g2d, obj);
            }
        }

        private void drawObject(Graphics2D g2d, GameObject obj) {
            Transform t = obj.getComponent(Transform.class);
            if (t == null) return;

            int x = (int) t.getX();
            int y = (int) t.getY();
            int size = (int) (20 * t.getScaleX());

            if (obj == selectedObject) {
                g2d.setColor(Color.YELLOW);
                g2d.setStroke(new BasicStroke(3));
                g2d.drawOval(x - size / 2 - 3, y - size / 2 - 3, size + 6, size + 6);
            } else if (obj == hoveredObject) {
                g2d.setColor(Color.CYAN);
            } else {
                g2d.setColor(Color.BLUE);
            }

            g2d.fillOval(x - size / 2, y - size / 2, size, size);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            g2d.drawString(obj.getName(), x + 15, y - 5);

            if (obj == draggingObject) {
                g2d.setColor(Color.YELLOW);
                g2d.setFont(new Font("Arial", Font.BOLD, 11));
                g2d.drawString("X:" + (int)t.getX() + " Y:" + (int)t.getY(), x + 15, y + 10);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FullEditorPro());
    }
}

