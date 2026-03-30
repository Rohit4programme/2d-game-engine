package com.gameengine.gameplay;

import java.util.*;

public class QuestSystem {

    public enum QuestStatus { NOT_STARTED, IN_PROGRESS, COMPLETED, FAILED, ABANDONED }

    public static class Quest {
        public String id;
        public String title;
        public String description;
        public QuestStatus status;
        public String questGiver;
        public String reward;
        public int rewardXP;
        public List<String> objectives;
        public Map<String, Boolean> objectiveStatus;

        public Quest(String id, String title) {
            this.id = id;
            this.title = title;
            this.status = QuestStatus.NOT_STARTED;
            this.objectives = new ArrayList<>();
            this.objectiveStatus = new HashMap<>();
        }

        public void addObjective(String objective) {
            objectives.add(objective);
            objectiveStatus.put(objective, false);
        }

        public void completeObjective(String objective) {
            objectiveStatus.put(objective, true);
        }

        public boolean allObjectivesComplete() {
            return objectiveStatus.values().stream().allMatch(v -> v);
        }
    }

    private Map<String, Quest> quests;
    private Set<String> activeQuests;
    private Set<String> completedQuests;

    public QuestSystem() {
        this.quests = new HashMap<>();
        this.activeQuests = new HashSet<>();
        this.completedQuests = new HashSet<>();
    }

    public void registerQuest(Quest quest) {
        quests.put(quest.id, quest);
    }

    public void startQuest(String questId) {
        Quest quest = quests.get(questId);
        if (quest != null) {
            quest.status = QuestStatus.IN_PROGRESS;
            activeQuests.add(questId);
        }
    }

    public void completeQuest(String questId) {
        Quest quest = quests.get(questId);
        if (quest != null) {
            quest.status = QuestStatus.COMPLETED;
            activeQuests.remove(questId);
            completedQuests.add(questId);
        }
    }

    public void abandonQuest(String questId) {
        Quest quest = quests.get(questId);
        if (quest != null) {
            quest.status = QuestStatus.ABANDONED;
            activeQuests.remove(questId);
        }
    }

    public List<Quest> getActiveQuests() {
        List<Quest> active = new ArrayList<>();
        for (String id : activeQuests) {
            active.add(quests.get(id));
        }
        return active;
    }

    public Quest getQuest(String questId) {
        return quests.get(questId);
    }

    public int getActiveQuestCount() { return activeQuests.size(); }
    public int getCompletedQuestCount() { return completedQuests.size(); }
    public Set<String> getCompletedQuests() { return new HashSet<>(completedQuests); }
}

