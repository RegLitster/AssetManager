package com.pluralsight;

public class Vehicle extends Asset{
    private String makeModel;
    private int year,odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    @Override
    public double getValue() {
        return ((year <= 3 ? originalCost * (1 - 0.03 * year)
                : (year <= 6 ? originalCost * (1 - 0.06 * year)
                : (year <= 10 ? originalCost * (1 - 0.08 * year)
                : 1000))))
                * ((odometer > 100000 && !makeModel.contains("Honda") && !makeModel.contains("Toyota")) ? 0.75 : 1);
    }
}
