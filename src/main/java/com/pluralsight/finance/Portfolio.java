package com.pluralsight.finance;

import java.util.Comparator;
import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner, List<Valuable> assets) {
        this.name = name;
        this.owner = owner;
        this.assets = assets;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<Valuable> getAssets() {
        return assets;
    }

    public void setAssets(List<Valuable> assets) {
        this.assets = assets;
    }

    public void add(Valuable valuable){
        assets.add(valuable);
    }

    public double getValue() {
        return assets.stream()
                .mapToDouble(Valuable::getValue)
                .sum();
    }

    public double getMostValuable() {
        return assets.stream()
            .max(Comparator.comparingDouble(Valuable::getValue))
            .map(Valuable::getValue)
            .orElse(0.0);
    }

    public double getLeastValuable() {
        return assets.stream()
                .min(Comparator.comparingDouble(Valuable::getValue))
                .map(Valuable::getValue)
                .orElse(0.0);
    }
}
