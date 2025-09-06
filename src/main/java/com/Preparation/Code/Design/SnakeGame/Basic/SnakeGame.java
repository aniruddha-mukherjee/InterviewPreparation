package com.Preparation.Code.Design.SnakeGame.Basic;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class SnakeGame {
    private final int width;
    private final int height;
    private final int[][] food;
    private final Deque<int[]> snake; //store body positions
    private final Set<String> bodySet; //for quick collision checking
    private int foodIndex = 0;
    private int score = 0;

    public SnakeGame(int width, int height, int[][] food) {
        this.width = width;
        this.height = height;
        this.food = food;
        this.foodIndex = 0;
        this.score = 0;
        this.snake = new LinkedList<>();
        this.bodySet = new HashSet<>();
        int[] firstPosition = {0, 0};
        snake.offer(firstPosition);
        this.addToBodySet(firstPosition);
    }

    private int[] calculatenewPosition(String direction) {
        int[] head = snake.peekFirst();
        int r = head[0], c = head[1];
        char d = direction.charAt(0);

        int nc = c, nr = r;

        switch (d) {
            case 'U':
                nr--;
                break;
            case 'D':
                nr++;
                break;
            case 'R':
                nc++;
                break;
            case 'L':
                nc--;
                break;
            default:
                throw new IllegalArgumentException();
        }
        return new int[]{nr, nc};
    }

    public int move(String direction) {
        int[] newHead = calculatenewPosition(direction);
        if (newHead[0] < 0 || newHead[0] >= height)
            return -1;

        if (newHead[1] < 0 || newHead[1] >= width)
            return -1;

        int[] tail = snake.peekLast();
        removeFromBodySet(tail);

        if (bodySetContains(tail))
            return -1;

        snake.offerFirst(newHead);
        addToBodySet(newHead);

        if (containsFood(newHead)) { //food found, size increases
            this.score++;
            this.foodIndex++;
            addToBodySet(tail);
        } else { //remove tail from body
            snake.pollLast();
        }




        //food logic to remove tail or keep

        //System.out.println("Head Position after " +direction+ " is "+newHead[0] +","+newHead[1]);
        return score;
    }

    private boolean containsFood(int[] newHead) {
        return this.foodIndex < this.food.length && newHead[0] == food[foodIndex][0] && newHead[1] == food[foodIndex][1];
    }

    private boolean bodySetContains(int[] position) {
        return bodySet.contains(encode(position));
    }

    private void removeFromBodySet(int[] position) {
        bodySet.remove(encode(position));
    }

    private void addToBodySet(int[] position) {
        bodySet.add(encode(position));
    }

    private String encode(int[] position) {
        return (String.valueOf(position[0]) + ',' + position[1]);
    }
}



