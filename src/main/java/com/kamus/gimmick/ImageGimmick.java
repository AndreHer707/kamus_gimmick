
package com.kamus.gimmick;

public class ImageGimmick implements GimmickInterface {

    private final String imagePath;

    public ImageGimmick(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String trigger() {
        return imagePath;
    }
}
