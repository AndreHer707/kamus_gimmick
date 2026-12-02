package com.kamus.dictionary;

import com.kamus.tree.RedBlackTree;
import com.kamus.utils.State;
import java.util.List;

public class Dictionary {
    private final RedBlackTree indoToEngTree = new RedBlackTree();
    private final RedBlackTree engToIndoTree = new RedBlackTree();

    public void addPair(String indonesia, String inggris) {
        if (indonesia != null && !indonesia.isBlank() && inggris != null && !inggris.isBlank()) {
            String indo = indonesia.trim();
            indoToEngTree.insert(indo, inggris.trim());

            // "house; home" dipecah supaya "house" maupun "home" bisa dicari.
            // Jika satu kata Inggris punya banyak padanan Indonesia, digabung.
            for (String part : inggris.split(";")) {
                String eng = part.trim();
                if (eng.isEmpty()) continue;

                String existing = engToIndoTree.search(eng);
                if (existing == null) {
                    engToIndoTree.insert(eng, indo);
                } else if (!existing.contains(indo)) {
                    engToIndoTree.insert(eng, existing + "; " + indo);
                }
            }
        }
    }

    public String lookup(String word, State state) {
        if (state == State.ENG_TO_INDO) {
            return engToIndoTree.search(word);
        }
        return indoToEngTree.search(word);
    }

    /** Seluruh kata pada arah terjemahan tertentu, urut abjad (in-order traversal RBT). */
    public List<String> getWords(State state) {
        return (state == State.ENG_TO_INDO ? engToIndoTree : indoToEngTree).inOrderKeys();
    }

    public int getTotalWords() {
        return indoToEngTree.getSize();
    }
}
