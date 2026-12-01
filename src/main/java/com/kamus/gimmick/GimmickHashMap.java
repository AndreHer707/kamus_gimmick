package com.kamus.gimmick;

public class GimmickHashMap {
    private final GimmickNode[] buckets = new GimmickNode[16];

    private int getIndex(String key) {
        return Math.abs(key.toLowerCase().hashCode()) % buckets.length;
    }

    public void put(String key, GimmickInterface gimmick) {
        int idx = getIndex(key);
        GimmickNode curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equalsIgnoreCase(key)) {
                curr.gimmick = gimmick;
                return;
            }
            curr = curr.next;
        }
        GimmickNode node = new GimmickNode(key, gimmick);
        node.next = buckets[idx];
        buckets[idx] = node;
    }

    public GimmickInterface get(String key) {
        int idx = getIndex(key);
        GimmickNode curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equalsIgnoreCase(key)) {
                return curr.gimmick;
            }
            curr = curr.next;
        }
        return null;
    }
}
