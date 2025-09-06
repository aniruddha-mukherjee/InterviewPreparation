package com.Preparation.Code.Design.SnakeGame.Advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    public void testBoardCreation() {
        Board board = new Board(10, 8, false);
        assertNotNull(board);
    }

    @Test
    public void testOutOfBoundsWithoutWrapAround() {
        Board board = new Board(10, 8, false);

        // Test boundaries
        assertFalse(board.isOutOfBounds(new Position(0, 0))); // top-left corner
        assertFalse(board.isOutOfBounds(new Position(7, 9))); // bottom-right corner

        // Test out of bounds
        assertTrue(board.isOutOfBounds(new Position(-1, 5))); // above
        assertTrue(board.isOutOfBounds(new Position(8, 5))); // below
        assertTrue(board.isOutOfBounds(new Position(5, -1))); // left
        assertTrue(board.isOutOfBounds(new Position(5, 10))); // right
    }

    @Test
    public void testOutOfBoundsWithWrapAround() {
        Board board = new Board(10, 8, true);

        // With wrap-around enabled, nothing should be out of bounds
        assertFalse(board.isOutOfBounds(new Position(-1, 5)));
        assertFalse(board.isOutOfBounds(new Position(8, 5)));
        assertFalse(board.isOutOfBounds(new Position(5, -1)));
        assertFalse(board.isOutOfBounds(new Position(5, 10)));
    }

    @Test
    public void testNormalizePosition() {
        Board board = new Board(10, 8, true);

        // Test normal positions
        Position normal = new Position(5, 5);
        assertEquals(normal, board.normalize(normal));

        // Test wrap around for negative values
        assertEquals(new Position(7, 9), board.normalize(new Position(-1, -1)));

        // Test wrap around for values larger than dimensions
        assertEquals(new Position(0, 0), board.normalize(new Position(8, 10)));

        // Test wrap around multiple times
        assertEquals(new Position(1, 2), board.normalize(new Position(17, 22))); // (17 % 8, 22 % 10)
    }
}
