package com.pluralsight;

import com.pluralsight.enums.SauceType;

public class Sauce {
    private SauceType sauce;

    public Sauce(SauceType sauce) {
        this.sauce = sauce;
    }

    public SauceType getSauce() {
        return sauce;
    }

    public void setSauce(SauceType sauce) {
        this.sauce = sauce;
    }
}
