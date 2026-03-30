package com.gameengine.ai;

import java.util.*;

public class DialogueSystem {

    public static class DialogueNode {
        public String id;
        public String text;
        public List<DialogueChoice> choices;
        public Runnable onDisplay;

        public DialogueNode(String id, String text) {
            this.id = id;
            this.text = text;
            this.choices = new ArrayList<>();
        }

        public void addChoice(String text, String nextNodeId) {
            choices.add(new DialogueChoice(text, nextNodeId));
        }

        public void setOnDisplay(Runnable runnable) {
            this.onDisplay = runnable;
        }
    }

    public static class DialogueChoice {
        public String text;
        public String nextNodeId;

        public DialogueChoice(String text, String nextNodeId) {
            this.text = text;
            this.nextNodeId = nextNodeId;
        }
    }

    private Map<String, DialogueNode> dialogueTree;
    private DialogueNode currentNode;
    private String currentNodeId;
    private boolean isActive;

    public DialogueSystem() {
        this.dialogueTree = new HashMap<>();
        this.isActive = false;
    }

    public void addNode(DialogueNode node) {
        dialogueTree.put(node.id, node);
    }

    public void startDialogue(String nodeId) {
        if (dialogueTree.containsKey(nodeId)) {
            currentNodeId = nodeId;
            currentNode = dialogueTree.get(nodeId);
            isActive = true;
            if (currentNode.onDisplay != null) {
                currentNode.onDisplay.run();
            }
        }
    }

    public void selectChoice(int choiceIndex) {
        if (currentNode != null && choiceIndex >= 0 && choiceIndex < currentNode.choices.size()) {
            DialogueChoice choice = currentNode.choices.get(choiceIndex);
            startDialogue(choice.nextNodeId);
        }
    }

    public void endDialogue() {
        isActive = false;
        currentNode = null;
        currentNodeId = null;
    }

    public boolean isActive() { return isActive; }
    public DialogueNode getCurrentNode() { return currentNode; }
    public String getCurrentNodeId() { return currentNodeId; }
    public Map<String, DialogueNode> getDialogueTree() { return dialogueTree; }
}

