package com.Preparation.Code.Design.SnakeGame.Advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SnakeGameTest {

    @Test
    public void testGameInitialization() {
        int[][] food = {{1, 1}, {2, 2}};
        SnakeGame game = new SnakeGame(10, 10, food, false);
        assertEquals(0, game.move("R")); // Initial score should be 0
    }

    @Test
    public void testEatingFood() {
        int[][] food = {{0, 1}}; // Food right next to starting position
        SnakeGame game = new SnakeGame(10, 10, food, false);
        assertEquals(1, game.move("R")); // Score should be 1 after eating food
    }

    @Test
    public void testCollisionWithWall() {
        SnakeGame game = new SnakeGame(3, 3, new int[][]{}, false);
        assertEquals(0, game.move("R")); // Valid move
        assertEquals(0, game.move("R")); // Valid move
        assertEquals(-1, game.move("R")); // Hit wall
    }

    @Test
    public void testWrapAroundEnabled() {
        SnakeGame game = new SnakeGame(3, 3, new int[][]{}, true);
        assertEquals(0, game.move("R")); // Move right
        assertEquals(0, game.move("R")); // Move right
        assertEquals(0, game.move("R")); // Should wrap to left side
        // Snake should now be at (0, 0)
        assertEquals(0, game.move("R")); // Can continue moving
    }

    @Test
    public void testSelfCollision() {
        // Creating a snake that will form a 'C' shape, then try to hit its own body
        int[][] food = {{0, 1}, {0, 2}}; // Food to grow the snake
        SnakeGame game = new SnakeGame(5, 5, food, false);
        assertEquals(1, game.move("R")); // Eat first food - snake is now length 2
        assertEquals(2, game.move("R")); // Eat second food - snake is now length 3
        assertEquals(2, game.move("D")); // Move down
        assertEquals(-1, game.move("U")); // Try to move up into middle of snake's body - should fail
    }

    @Test
    public void testMultipleFoodConsumption() {
        int[][] food = {{0, 1}, {0, 2}, {0, 3}};
        SnakeGame game = new SnakeGame(5, 5, food, false);
        assertEquals(1, game.move("R")); // Eat first food
        assertEquals(2, game.move("R")); // Eat second food
        assertEquals(3, game.move("R")); // Eat third food
    }

    @Test
    public void testAllDirectionalMovement() {
        SnakeGame game = new SnakeGame(5, 5, new int[][]{}, false);
        assertEquals(0, game.move("R")); // Move right
        assertEquals(0, game.move("D")); // Move down
        assertEquals(0, game.move("L")); // Move left
        assertEquals(0, game.move("U")); // Move up
    }
}
