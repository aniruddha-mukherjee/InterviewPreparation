package com.Preparation.Code.Design.SnakeGame;
import com.Preparation.Code.Design.SnakeGame.Advanced.SnakeGame;

public class Main {
    public static void main(String[] args) {
        /*SnakeGame game = new SnakeGame(3, 2, new int[][] {{1,2}, {0,1}}, true);
        System.out.println(game.move("R")); // ?
        System.out.println(game.move("D")); // ?
        System.out.println(game.move("R")); // ?
        System.out.println(game.move("U")); // ?
        System.out.println(game.move("L")); // ?
        System.out.println(game.move("U")); // ?=
         */

        int[][] food = { {0,1}, {0,2}, {1,2} }; // food positions
        SnakeGame game = new SnakeGame(3, 3, food, true); // wrap-around enabled

        System.out.println(game.move("R")); // eats food (0,1) → score = 1
        System.out.println(game.move("R")); // eats food (0,2) → score = 2
        System.out.println(game.move("D")); // eats food (1,2) → score = 3
        System.out.println(game.move("L")); // moves to (1,1) → score = 3
        System.out.println(game.move("L")); // moves to (1,0) → score = 3
        System.out.println(game.move("L")); // wraps to (1,2), but body there → -1

    }
}
