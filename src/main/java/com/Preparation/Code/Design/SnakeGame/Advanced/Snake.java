package com.Preparation.Code.Design.SnakeGame.Advanced;

import java.util.Deque;
import java.util.Set;

public class Snake {
    private final Deque<Position> body;
    private final Set<Position> occupied;

    public Snake(Position start) {
        body = new java.util.LinkedList<>();
        occupied = new java.util.HashSet<>();
        body.addFirst(start);
        occupied.add(start);
    }

    public Position getHead() {
        return body.peekFirst();
    }

    public Position getTail() {
        return body.peekLast();
    }

    public void growHead(Position newHead) {
        body.addFirst(newHead);
        occupied.add(newHead);
    }

    public Position removeTail() {
        Position tail = body.removeLast();
        occupied.remove(tail);
        return tail;
    }

    public boolean contains(Position position) {
        return occupied.contains(position);
    }

    public Position move(Position newHead) {
        body.addFirst(newHead);
        occupied.add(newHead);
        Position tail = removeTail();
        return tail;
    }
}
