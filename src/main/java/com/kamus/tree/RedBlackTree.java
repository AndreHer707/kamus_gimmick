package com.kamus.tree;

import java.util.ArrayList;
import java.util.List;

public class RedBlackTree {
    private RBNode root;
    private int size;

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    private boolean isRed(RBNode node) {
        return node != null && node.color == RBNode.RED;
    }

    private void rotateLeft(RBNode x) {
        RBNode y = x.right;
        if (y == null) return;

        x.right = y.left;
        if (y.left != null) {
            y.left.parent = x;
        }

        y.parent = x.parent;
        if (x.parent == null) {
            root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }

        y.left = x;
        x.parent = y;
    }

    private void rotateRight(RBNode y) {
        RBNode x = y.left;
        if (x == null) return;

        y.left = x.right;
        if (x.right != null) {
            x.right.parent = y;
        }

        x.parent = y.parent;
        if (y.parent == null) {
            root = x;
        } else if (y == y.parent.right) {
            y.parent.right = x;
        } else {
            y.parent.left = x;
        }

        x.right = y;
        y.parent = x;
    }

    public void insert(String key, String value) {
        if (key == null || key.isBlank()) return;

        String normalizedKey = key.trim().toLowerCase();
        RBNode parent = null;
        RBNode current = root;

        while (current != null) {
            parent = current;
            int cmp = normalizedKey.compareTo(current.key);
            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                current.value = value;
                return;
            }
        }

        RBNode newNode = new RBNode(normalizedKey, value, RBNode.RED);
        newNode.parent = parent;
        size++;

        if (parent == null) {
            root = newNode;
        } else if (normalizedKey.compareTo(parent.key) < 0) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        fixInsert(newNode);
    }

    private void fixInsert(RBNode node) {
        while (node != root && isRed(node.parent)) {
            RBNode parent = node.parent;
            RBNode grandparent = parent.parent;
            if (grandparent == null) break;

            if (parent == grandparent.left) {
                RBNode uncle = grandparent.right;
                if (isRed(uncle)) {
                    parent.color = RBNode.BLACK;
                    uncle.color = RBNode.BLACK;
                    grandparent.color = RBNode.RED;
                    node = grandparent;
                } else {
                    if (node == parent.right) {
                        node = parent;
                        rotateLeft(node);
                        parent = node.parent;
                        grandparent = parent.parent;
                    }
                    parent.color = RBNode.BLACK;
                    if (grandparent != null) {
                        grandparent.color = RBNode.RED;
                        rotateRight(grandparent);
                    }
                }
            } else {
                RBNode uncle = grandparent.left;
                if (isRed(uncle)) {
                    parent.color = RBNode.BLACK;
                    uncle.color = RBNode.BLACK;
                    grandparent.color = RBNode.RED;
                    node = grandparent;
                } else {
                    if (node == parent.left) {
                        node = parent;
                        rotateRight(node);
                        parent = node.parent;
                        grandparent = parent.parent;
                    }
                    parent.color = RBNode.BLACK;
                    if (grandparent != null) {
                        grandparent.color = RBNode.RED;
                        rotateLeft(grandparent);
                    }
                }
            }
        }
        if (root != null) {
            root.color = RBNode.BLACK;
        }
    }

    public String search(String key) {
        if (key == null || key.isBlank()) return null;

        String normalizedKey = key.trim().toLowerCase();
        RBNode current = root;

        while (current != null) {
            int cmp = normalizedKey.compareTo(current.key);
            if (cmp == 0) {
                return current.value;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    public List<String> inOrderKeys() {
        List<String> keys = new ArrayList<>();
        inOrderRec(root, keys);
        return keys;
    }

    private void inOrderRec(RBNode node, List<String> keys) {
        if (node != null) {
            inOrderRec(node.left, keys);
            keys.add(node.key);
            inOrderRec(node.right, keys);
        }
    }
}
