package com.pluralsight;

import javax.security.auth.callback.CallbackHandler;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();

        Asset house = new House("Condo", "2026", 8000000, "123 Main Street", 1, 8000, 214324);
        assets.add(house);

        Asset car = new Vehicle("Black, good condition, sports car", "2021", 123455, "Mazda", 2019, 120000);
        assets.add(car);

        Asset toothFairyCash = new Cash("Collection from the tooth fairy", "2016", 0, 25, 4, 2, 2);
        assets.add(toothFairyCash);

        for (Asset a : assets) {

            if (a instanceof  House) {
                House h = (House) a;
                System.out.printf("ASSET: %s | DATE ACQUIRED: %s | ADDRESS: %s | VALUE: $%,.2f%n", a.getDescription(), h.getAddress(), a.getOriginalCost(), a.getValue());
            } else if (a instanceof Vehicle) {
                Vehicle v = (Vehicle) a;
                System.out.printf("ASSET: %s | MAKE & MODEL: %s | ORIGINAL COST: $%,.2f | VALUE: $%,.2f%n", a.getDescription(), v.getMakeModel(), a.getOriginalCost(), a.getValue());
            } else if (a instanceof Cash) {
                Cash c = (Cash) a;
                System.out.printf("ASSET: %s | ONES: $%.2f | FIVES: $%.2f | TENS: $%.2f | TWENTIES: $%.2f | TOTAL: $%.2f", a.getDescription(), c.getOnes(), c.getFives(), c.getTens(), c.getTwenties(), c.getValue());
            }
        }
    }

}