package com.kamus.dictionary;

import com.kamus.tree.RedBlackTree;
import com.kamus.utils.State;

public class Dictionary {
    private final RedBlackTree indoToEngTree = new RedBlackTree();
    private final RedBlackTree engToIndoTree = new RedBlackTree();

    public void addPair(String indonesia, String inggris) {
        if (indonesia != null && !indonesia.isBlank() && inggris != null && !inggris.isBlank()) {
            indoToEngTree.insert(indonesia, inggris.trim());
            engToIndoTree.insert(inggris, indonesia.trim());
        }
    }

    public String lookup(String word, State state) {
        if (state == State.ENG_TO_INDO) {
            return engToIndoTree.search(word);
        }
        return indoToEngTree.search(word);
    }

    public int getTotalWords() {
        return indoToEngTree.getSize();
    }
}
