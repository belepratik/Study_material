package STRUCTURAL_PATTERN.Decorator;

public class EnhancedCoffeeMachine implements CoffeeMachine {
    private NormalCoffeeMachine coffeeMachine;

    public EnhancedCoffeeMachine(NormalCoffeeMachine coffeeMachine) {
        this.coffeeMachine = coffeeMachine;
    }

    @Override
    public void makeSmallCoffee() {
        System.out.println("Making small coffee with enhancements...");
        coffeeMachine.makeSmallCoffee();
    }

    //Unaltered
    @Override
    public void makeMediumCoffee() {
        coffeeMachine.makeMediumCoffee();
    }
    
    //Extended functionality
    public void makeLargeCoffee() {
        System.out.println("Making large coffee with enhancements...");
        System.out.println("Adding extra milk and sugar...");
    }
}
