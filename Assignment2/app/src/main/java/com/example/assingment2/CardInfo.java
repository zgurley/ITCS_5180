package com.example.assingment2;

public class CardInfo {
    private int imageViewId;
    private int drawableId;
    private boolean isFilled = false;

    public CardInfo(int imageViewId, int drawableId) {
        this.imageViewId = imageViewId;
        this.drawableId = drawableId;
    }

    public int getImageViewId() {
        return imageViewId;
    }

    public void setImageViewId(int imageViewId) {
        this.imageViewId = imageViewId;
    }

    public int getDrawableId() {
        return drawableId;
    }

    public void setDrawableId(int drawableId) {
        this.drawableId = drawableId;
    }

    public boolean getIsFilled() {
        return isFilled;
    }

    public void setIsFilled(boolean isFilled) {
        this.isFilled = isFilled;
    }

    @Override
    public String toString() {
        return "CardInfo{" +
                "imageViewId=" + imageViewId +
                ", drawableId=" + drawableId +
                ", isFilled=" + isFilled +
                '}';
    }
}
