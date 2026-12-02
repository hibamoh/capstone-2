package com.pluralsight;

import com.pluralsight.enums.Sauces;

public class Sauce {
    private Sauces sauce;

    public Sauce(Sauces sauce) {
        this.sauce = sauce;
    }

    public Sauces getSauce() {
        return sauce;
    }

    public void setSauce(Sauces sauce) {
        this.sauce = sauce;
    }
}
