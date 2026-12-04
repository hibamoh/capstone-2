package com.pluralsight;

import com.pluralsight.enums.SauceType;

public class Sauce {
    private SauceType sauce;
    private boolean onTheSide;

    public Sauce(SauceType sauce,boolean onTheSide) {

        this.sauce = sauce;
        this.onTheSide = onTheSide;
    }

    public boolean isOnTheSide() {
        return onTheSide;
    }

    public void setOnTheSide(boolean onTheSide) {
        this.onTheSide = onTheSide;
    }

    public SauceType getSauce() {
        return sauce;
    }

    public void setSauce(SauceType sauce) {
        this.sauce = sauce;
    }
}
