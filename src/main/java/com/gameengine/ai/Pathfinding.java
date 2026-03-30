package com.gameengine.ai;

import java.util.*;

public class Pathfinding {
    private static final float HEURISTIC_WEIGHT = 1.0f;

    public static class Node {
        public float x, y;
        public float g, h, f;
        public Node parent;

        public Node(float x, float y) {
            this.x = x;
            this.y = y;
            this.parent = null;
        }
    }

    public static List<float[]> findPath(float startX, float startY,
                                         float goalX, float goalY,
                                         float[][] walkableGrid,
                                         float gridSize) {
        Node startNode = new Node(startX, startY);
        Node goalNode = new Node(goalX, goalY);

        PriorityQueue<Node> openSet = new PriorityQueue<>((a, b) -> Float.compare(a.f, b.f));
        Set<String> closedSet = new HashSet<>();

        startNode.g = 0;
        startNode.h = heuristic(startNode.x, startNode.y, goalX, goalY);
        startNode.f = startNode.h;
        openSet.add(startNode);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (Math.abs(current.x - goalX) < gridSize && Math.abs(current.y - goalY) < gridSize) {
                return reconstructPath(current);
            }

            String key = (int)current.x + "," + (int)current.y;
            closedSet.add(key);

            float[][] neighbors = {
                {current.x + gridSize, current.y},
                {current.x - gridSize, current.y},
                {current.x, current.y + gridSize},
                {current.x, current.y - gridSize}
            };

            for (float[] neighbor : neighbors) {
                if (!isWalkable(neighbor[0], neighbor[1], walkableGrid)) continue;

                String nKey = (int)neighbor[0] + "," + (int)neighbor[1];
                if (closedSet.contains(nKey)) continue;

                Node neighborNode = new Node(neighbor[0], neighbor[1]);
                float newG = current.g + distance(current.x, current.y, neighbor[0], neighbor[1]);

                if (newG < neighborNode.g || neighborNode.g == 0) {
                    neighborNode.parent = current;
                    neighborNode.g = newG;
                    neighborNode.h = heuristic(neighbor[0], neighbor[1], goalX, goalY);
                    neighborNode.f = neighborNode.g + neighborNode.h;
                    openSet.add(neighborNode);
                }
            }
        }

        return new ArrayList<>();
    }

    private static float heuristic(float x1, float y1, float x2, float y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private static float distance(float x1, float y1, float x2, float y2) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        return (float)Math.sqrt(dx * dx + dy * dy);
    }

    private static boolean isWalkable(float x, float y, float[][] grid) {
        int gx = (int)(x / 32);
        int gy = (int)(y / 32);
        return gx >= 0 && gx < grid.length && gy >= 0 && gy < grid[0].length && grid[gy][gx] == 1;
    }

    private static List<float[]> reconstructPath(Node node) {
        List<float[]> path = new ArrayList<>();
        while (node != null) {
            path.add(0, new float[]{node.x, node.y});
            node = node.parent;
        }
        return path;
    }
}

