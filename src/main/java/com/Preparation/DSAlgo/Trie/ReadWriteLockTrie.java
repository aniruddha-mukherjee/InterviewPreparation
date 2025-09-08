package com.Preparation.DSAlgo.Trie;

import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockTrie implements ITrie{

    private final Node root;
    private final ReentrantReadWriteLock readWriteLock;

    public ReadWriteLockTrie() {
        this.root = new Node(false);
        this.readWriteLock =  new ReentrantReadWriteLock();
    }

    @Override
    public void insert(String word) {
        if (!isValidWord(word))
            return;
        ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
        writeLock.lock();
        try {
            Node current = root;
            for(Character c: word.toCharArray()) {
                current = current.getOrCreateChild(c, false);
            }
            current.setWord(true);
        } finally {
            writeLock.unlock();
        }
    }

    private boolean isValidWord(String word) {
        return !(word == null || word.isEmpty());
    }

    @Override
    public boolean search(String word) {
        if (!isValidWord(word))
            return false;

        ReentrantReadWriteLock.ReadLock readLock = this.readWriteLock.readLock();
        try {
            readLock.lock();
            Node current = root;
            for(Character c: word.toCharArray()) {
                current = current.getChild(c);
                if (current == null)
                    return false;
            }
            return current.isWord();
        } finally {
            readLock.unlock();
        }

    }

    @Override
    public boolean startsWith(String word) {
        if (!isValidWord(word))
            return false;
        Node current = root;
        for (Character c : word.toCharArray()) {
            current = current.getChild(c);
            if (current == null)
                return false;
        }
        return true;
    }

    /**
     *
     * @param prefix
     * @param limit <=0 return all words, >0 return exact number of words in lexicographically sorted order
     * @return
     */
    @Override
    public List<String> autoComplete(String prefix, int limit) {
        List<String> wordList = new ArrayList<>();
        if (!isValidWord(prefix))
            return wordList;
        ReentrantReadWriteLock.ReadLock readLock = this.readWriteLock.readLock();
        try {
            readLock.lock();
            Node current = root;
            for (Character c : prefix.toCharArray()) {
                current = current.getChild(c);
                if (current == null)
                    return wordList;
            }
            //reached the current prefix;
            Deque<Pair> stack = new ArrayDeque<>();

            stack.push(new Pair(current, new StringBuilder(prefix)));

            while(!stack.isEmpty() && (limit<=0 || wordList.size() < limit)) {
                Pair p = stack.pop();
                if (p.node.isWord())
                    wordList.add(p.stringBuilder.toString()); //create new word and add to list

                //push the children in reverse order
                for (Map.Entry<Character, Node> mapEntry: p.node.getChildrenInDescendingOrder().entrySet()) {
                    stack.push(new Pair(mapEntry.getValue(),new StringBuilder(p.stringBuilder).append(mapEntry.getKey())));
                }
            }

            return wordList;
        } finally {
            readLock.unlock();
        }
    }

    private static class Pair {
        final Node node;
        final StringBuilder stringBuilder;

        public Pair(Node node, StringBuilder stringBuilder) {
            this.node = node;
            this.stringBuilder = stringBuilder;
        }
    }
}
