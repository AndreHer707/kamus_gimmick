package com.kamus.tree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RedBlackTreeTest {
    @Test
    void testInsertAndSearch() {
        RedBlackTree rbt = new RedBlackTree();
        rbt.insert("pohon", "tree");
        rbt.insert("apel", "apple");
        rbt.insert("rumah", "house");

        assertEquals(3, rbt.getSize());
        assertEquals("apple", rbt.search("apel"));
        assertEquals("house", rbt.search("RUMAH"));
        assertNull(rbt.search("tidakada"));
    }
}
