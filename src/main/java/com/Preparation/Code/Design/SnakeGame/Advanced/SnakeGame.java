package com.Preparation.Code.Design.SnakeGame.Advanced;

import java.util.Map;

public class SnakeGame {
    private final Board board;
    private final Snake snake;
    private final FoodManager foodManager;

    private final Position STARTING_POSITION = new Position(0,0);

    private int score ;

    private final Map<String, int[]> DIR_MAP = Map.of(
            "U", new int[]{-1,0},
            "D", new int[]{1,0},
            "L", new int[]{0,-1},
            "R", new int[]{0,1}
    );

    public SnakeGame(int width, int height, int[][] foodPositions, boolean isWrapAroundEnabled) {
        this.board = new Board(width, height, isWrapAroundEnabled);
        this.foodManager = new FoodManager(foodPositions);
        this.snake = new Snake(STARTING_POSITION);
    }

    public int move(String direction) {
        int[] delta = DIR_MAP.get(direction);
        Position head = snake.getHead();
        Position tail = snake.getTail();

        Position newHead = Position.addDelta(head, delta);

        if (board.isOutOfBounds(newHead))
            return -1;

        newHead = board.normalize(newHead);

        // Allow moving into tail position since tail will move before head gets there
        if (snake.contains(newHead) && !newHead.equals(tail))
            return -1;

        if (foodManager.hasFood() && foodManager.peekFood().equals(newHead)) {
            snake.growHead(newHead);
            foodManager.eatFood();
            score++;
        } else {
            snake.move(newHead);
        }
        return score;
    }
}
