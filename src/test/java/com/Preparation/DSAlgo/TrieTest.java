package com.Preparation.DSAlgo;

import com.Preparation.DSAlgo.Trie.ReadWriteLockTrie;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TrieTest {

    @Test
    public void testBasicInsertAndSearchTrue() {
        ReadWriteLockTrie trie = new ReadWriteLockTrie();

        trie.insert("bob");
        trie.insert("boba tunnel");

        assertTrue(trie.search("bob"));
    }

    @Test
    public void testBasicInsertAndSearchFalse() {
        ReadWriteLockTrie trie = new ReadWriteLockTrie();

        trie.insert("bob");
        trie.insert("boba tunnel");

        assertFalse(trie.search("boba"));
    }

    @Test
    public void testBasicStartsWithTrue() {
        ReadWriteLockTrie trie = new ReadWriteLockTrie();

        trie.insert("bob");
        trie.insert("boba tunnel");

        assertTrue(trie.startsWith("boba"));
    }

    @Test
    public void testBasicStartsWithFalse() {
        ReadWriteLockTrie trie = new ReadWriteLockTrie();

        trie.insert("bob");
        trie.insert("boba tunnel");

        assertFalse(trie.startsWith("bobx"));
    }

    @Test
    public void testBasicAutoComplete() {
        ReadWriteLockTrie trie = new ReadWriteLockTrie();

        trie.insert("bob");
        trie.insert("boba tunnel");

        assertEquals(Arrays.asList("bob", "boba tunnel"),trie.autoComplete("b", 0));
    }
}
