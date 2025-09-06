package com.Preparation.Code.Design.SnakeGame.Advanced;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FoodManagerTest {

    @Test
    public void testFoodManagerInitialization() {
        int[][] foodPositions = {{1, 2}, {3, 4}, {5, 6}};
        FoodManager foodManager = new FoodManager(foodPositions);
        assertTrue(foodManager.hasFood());
        Position expectedFirstFood = new Position(1, 2);
        assertEquals(expectedFirstFood, foodManager.peekFood());
    }

    @Test
    public void testEatFood() {
        int[][] foodPositions = {{1, 2}, {3, 4}};
        FoodManager foodManager = new FoodManager(foodPositions);

        // Check first food
        Position firstFood = foodManager.peekFood();
        assertEquals(new Position(1, 2), firstFood);

        // Eat first food and check second food
        foodManager.eatFood();
        Position secondFood = foodManager.peekFood();
        assertEquals(new Position(3, 4), secondFood);

        // Eat second food and verify no more food
        foodManager.eatFood();
        assertFalse(foodManager.hasFood());
        assertNull(foodManager.peekFood());
    }

    @Test
    public void testEmptyFoodManager() {
        int[][] foodPositions = {};
        FoodManager foodManager = new FoodManager(foodPositions);
        assertFalse(foodManager.hasFood());
        assertNull(foodManager.peekFood());
    }

    @Test
    public void testHasFood() {
        int[][] foodPositions = {{1, 2}};
        FoodManager foodManager = new FoodManager(foodPositions);
        assertTrue(foodManager.hasFood());
        foodManager.eatFood();
        assertFalse(foodManager.hasFood());
    }
}
