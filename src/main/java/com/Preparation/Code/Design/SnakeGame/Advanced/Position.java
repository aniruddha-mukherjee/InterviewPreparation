package com.Preparation.Code.Design.SnakeGame.Advanced;

import java.util.Objects;

public class Position {
    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public Position (int[] position) {
        this.row = position[0];
        this.col = position[1];
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (! (object instanceof Position))
            return false;
        Position position = (Position) object;
        return this.row == position.row && this.col == position.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public static Position addDelta(Position pos, int[] delta) {
        return new Position(pos.getRow() + delta[0], pos.getCol() + delta[1]);
    }
}
