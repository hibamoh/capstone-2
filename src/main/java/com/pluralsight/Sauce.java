package com.pluralsight;

import com.pluralsight.enums.SauceType;

public class Sauce {
    private SauceType sauce;
    private boolean onTheSide;

    public Sauce(boolean onTheSide, SauceType sauce) {
        this.onTheSide = onTheSide;
        this.sauce = sauce;
    }

    public Sauce(SauceType sauce, boolean onTheSide) {
        this.sauce = sauce;

    }

    public SauceType getSauce() {
        return sauce;
    }

    public void setSauce(SauceType sauce) {
        this.sauce = sauce;
    }
}
