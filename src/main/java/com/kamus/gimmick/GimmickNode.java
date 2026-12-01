package com.kamus.gimmick;

public class GimmickNode {
    String key;
    GimmickInterface gimmick;
    GimmickNode next;

    public GimmickNode(String key, GimmickInterface gimmick) {
        this.key = key;
        this.gimmick = gimmick;
    }
}
