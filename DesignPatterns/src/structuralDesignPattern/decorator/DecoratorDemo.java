package structuralDesignPattern.decorator;

import structuralDesignPattern.decorator.Addons.Soy;
import structuralDesignPattern.decorator.Addons.Whip;

public class DecoratorDemo {
    public static void main(String[] args) {
        System.out.println("Testing the Decorator");
        // first create a beverage.
        Beverage b1 = new DarkRoast();
        System.out.println(b1.getCost());
        b1.getDescription();

        //add the addons to the beverage.
        System.out.println("Price after adding the Addons");
        b1 = new Whip(b1);
        System.out.println(b1.getCost());
        b1.getDescription();

        //Adding one more addon to the beverage
        System.out.println("Adding the Soy");
        b1 = new Soy(b1);
        System.out.println(b1.getCost());
        b1.getDescription();

    }
}
