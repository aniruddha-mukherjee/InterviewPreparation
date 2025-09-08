package com.Preparation.DSAlgo.Trie;

import java.util.List;

public interface ITrie {
    void insert(String word);
    boolean search(String word);
    boolean startsWith(String word);
    public List<String> autoComplete(String prefix, int limit);
}
