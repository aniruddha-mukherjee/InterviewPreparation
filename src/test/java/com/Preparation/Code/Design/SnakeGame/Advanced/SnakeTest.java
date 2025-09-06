package com.Preparation.Code.Design.SnakeGame.Advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SnakeTest {

    @Test
    public void testSnakeInitialization() {
        Position start = new Position(0, 0);
        Snake snake = new Snake(start);

        assertEquals(start, snake.getHead());
        assertEquals(start, snake.getTail());
        assertTrue(snake.contains(start));
    }

    @Test
    public void testSnakeMovement() {
        Snake snake = new Snake(new Position(0, 0));
        Position newHead = new Position(0, 1);

        Position removedTail = snake.move(newHead);
        assertEquals(new Position(0, 0), removedTail);
        assertEquals(newHead, snake.getHead());
        assertTrue(snake.contains(newHead));
        assertFalse(snake.contains(removedTail));
    }

    @Test
    public void testSnakeGrowth() {
        Snake snake = new Snake(new Position(0, 0));
        Position newHead = new Position(0, 1);

        snake.growHead(newHead);
        assertEquals(newHead, snake.getHead());
        assertEquals(new Position(0, 0), snake.getTail());
        assertTrue(snake.contains(newHead));
        assertTrue(snake.contains(new Position(0, 0)));
    }

    @Test
    public void testMultipleMovements() {
        Snake snake = new Snake(new Position(0, 0));
        snake.growHead(new Position(0, 1));  // Length 2
        snake.growHead(new Position(0, 2));  // Length 3

        // Move right
        Position removedTail = snake.move(new Position(0, 3));
        assertEquals(new Position(0, 0), removedTail);
        assertEquals(new Position(0, 3), snake.getHead());
        assertTrue(snake.contains(new Position(0, 3)));
        assertTrue(snake.contains(new Position(0, 2)));
        assertTrue(snake.contains(new Position(0, 1)));
        assertFalse(snake.contains(new Position(0, 0)));
    }

    @Test
    public void testTailRemoval() {
        Snake snake = new Snake(new Position(0, 0));
        snake.growHead(new Position(0, 1));

        Position removedTail = snake.removeTail();
        assertEquals(new Position(0, 0), removedTail);
        assertFalse(snake.contains(removedTail));
        assertEquals(new Position(0, 1), snake.getHead());
        assertEquals(new Position(0, 1), snake.getTail());
    }
}
