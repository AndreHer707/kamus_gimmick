package com.kamus.tree;

public class RBNode {
    public static final boolean RED = true;
    public static final boolean BLACK = false;

    String key;
    String value;
    boolean color;
    RBNode parent;
    RBNode left;
    RBNode right;

    public RBNode(String key, String value, boolean color) {
        this.key = key;
        this.value = value;
        this.color = color;
    }
}
