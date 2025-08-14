package structuralDesignPattern.decorator.Addons;

import structuralDesignPattern.decorator.Beverage;

public abstract class Addon extends Beverage {
    protected Beverage beverage;
    public Addon(Beverage beverage){
        this.beverage = beverage;
    }
}
