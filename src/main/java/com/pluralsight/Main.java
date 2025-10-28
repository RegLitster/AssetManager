package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> myAssets = new ArrayList<>();

        myAssets.add(new House("White House","July 4th 1776",232372,"1600 Pennsylvania Avenue NW, Washington, D.C",4,
                55000,18));
        myAssets.add(new House("Haunted House","Oct 31st 1984", 200000, "1428 Elm Street",
                4,6700,2));

        myAssets.add(new Vehicle("Race Car","April 2nd 2014",2000,"Honda Accord",2001,220000));
        myAssets.add(new Vehicle("Work Truck","Dec 5th 2020",15000,"Chevy Silverado",2009,270000));

        for (int i = 0; i < myAssets.size(); i++) {
            Asset asset = myAssets.get(i);
            String message = "";
//            System.out.println(asset.getDescription());
//            System.out.println(asset.getDataAcquired());
//            System.out.println(asset.getOriginalCost());
//            System.out.println(asset.getValue());

            if (myAssets.get(i) instanceof House) {
                House house = (House) myAssets.get(i);
                message = "House at " + house.getAddress();
            } else if (myAssets.get(i) instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) myAssets.get(i);
                message = "Vehicle: " +
                        vehicle.getYear() + " " + vehicle.getMakeModel();
            }
            System.out.println(message);

        }
    }
}
