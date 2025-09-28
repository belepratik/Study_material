package STRUCTURAL_PATTERN.Decorator;

public class NormalCoffeeMachine implements CoffeeMachine {

    @Override
    public void makeSmallCoffee() {
        System.out.println("Making small coffee...");
    }

    @Override
    public void makeMediumCoffee() {
        System.out.println("Making medium coffee...");
    }
    
}
