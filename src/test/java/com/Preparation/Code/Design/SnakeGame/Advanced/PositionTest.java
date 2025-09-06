package com.Preparation.Code.Design.SnakeGame.Advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testPositionCreation() {
        Position position = new Position(2, 3);
        assertEquals(2, position.getRow());
        assertEquals(3, position.getCol());
    }

    @Test
    public void testPositionCreationFromArray() {
        int[] coords = {4, 5};
        Position position = new Position(coords);
        assertEquals(4, position.getRow());
        assertEquals(5, position.getCol());
    }

    @Test
    public void testEquals() {
        Position pos1 = new Position(1, 2);
        Position pos2 = new Position(1, 2);
        Position pos3 = new Position(2, 1);

        assertEquals(pos1, pos2);
        assertNotEquals(pos3, pos1);
        assertNotEquals(null, pos1, "Position should not equal null");
        assertNotEquals("not a position", pos1, "Position should not equal string");
    }

    @Test
    public void testHashCode() {
        Position pos1 = new Position(1, 2);
        Position pos2 = new Position(1, 2);
        Position pos3 = new Position(2, 1);

        assertEquals(pos1.hashCode(), pos2.hashCode());
        assertNotEquals(pos1.hashCode(), pos3.hashCode());
    }
}
