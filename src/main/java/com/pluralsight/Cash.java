package com.pluralsight;

public class Cash extends Asset {
    private double ones;
    private double fives;
    private double tens;
    private double twenties;

    public Cash(String description, String dateAcquired, double originalCost, double ones, double fives, double tens, double twenties) {
        super(description, dateAcquired, originalCost);
        this.ones = ones;
        this.fives = fives;
        this.tens = tens;
        this.twenties = twenties;
    }

    public double getOnes() {
        return ones;
    }

    public double getFives() {
        return fives;
    }


    public double getTens() {
        return tens;
    }


    public double getTwenties() {
        return twenties;
    }


    public double getValue() {
        return (this.ones) + (this.fives * 5) + (this.tens * 10) + (this.twenties * 20);
    }
}
