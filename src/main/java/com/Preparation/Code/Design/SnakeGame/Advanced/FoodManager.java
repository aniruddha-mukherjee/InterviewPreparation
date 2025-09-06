package com.Preparation.Code.Design.SnakeGame.Advanced;

import java.util.ArrayDeque;
import java.util.Queue;

public class FoodManager {
    private final Queue<Position> foodQueue;


    public FoodManager(int[][] foodPositions) {
        foodQueue = new ArrayDeque<>(foodPositions.length);
        for (int[] arr : foodPositions) {
            Position foodPosition = new Position(arr);
            foodQueue.add(foodPosition);
        }
    }

    public Position peekFood() {
        return foodQueue.peek();
    }

    public void eatFood() {
        foodQueue.poll();
    }
    boolean hasFood() {
        return !foodQueue.isEmpty();
    }

}
