package com.Preparation.Code.Design.SnakeGame.Advanced;

public class Board {
    private final int width, height;
    private final boolean isWrapAroundEnabled;

    public Board(int width, int height, boolean isWrapAroundEnabled) {
        this.width = width;
        this.height = height;
        this.isWrapAroundEnabled = isWrapAroundEnabled;
    }

    boolean isOutOfBounds(Position pos) {
        if (isWrapAroundEnabled)
            return false;
        return pos.getRow() < 0 || pos.getRow() >= height || pos.getCol() < 0 || pos.getCol() >= width;
    }

    Position normalize(Position pos) {
        int row = (pos.getRow() + height) % height;
        int col = (pos.getCol() + width) % width;
        return new Position(row, col);
    }
}