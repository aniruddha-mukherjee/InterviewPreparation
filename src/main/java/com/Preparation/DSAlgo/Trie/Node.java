package com.Preparation.DSAlgo.Trie;

import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.function.Function;

public class Node {
    private SortedMap<Character,Node> children;
    private boolean isWord;

    public Node(boolean isWord) {
        this.isWord = isWord;
        this.children = new TreeMap<>();
    }

    public boolean isWord() {
        return isWord;
    }

    public void setWord(boolean word) {
        this.isWord = word;
    }

    public Node getChild(Character c) {
        return this.children.get(c);
    }

    public Node getOrCreateChild(Character c, boolean isWord) {
        return this.children.computeIfAbsent(c, k -> new Node(isWord));
    }

    public SortedMap<Character, Node> getChildrenInDescendingOrder() {
        return children;
    }
}
