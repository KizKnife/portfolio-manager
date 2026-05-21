package com.pluralsight.finance;

public class House extends FixedAsset{
    private int yearsBuilt;
    private int squareFeet;
    private int bedrooms;

    public House(int yearsBuilt, int squareFeet, int bedrooms) {
        this.yearsBuilt = yearsBuilt;
        this.squareFeet = squareFeet;
        this.bedrooms = bedrooms;
    }

    public int getYearsBuilt() {
        return yearsBuilt;
    }

    public void setYearsBuilt(int yearsBuilt) {
        this.yearsBuilt = yearsBuilt;
    }

    public int getSquareFeet() {
        return squareFeet;
    }

    public void setSquareFeet(int squareFeet) {
        this.squareFeet = squareFeet;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    @Override
    public double getValue() {
        return getMarketValue();
    }
}
