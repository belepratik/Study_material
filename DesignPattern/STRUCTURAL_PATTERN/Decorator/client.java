package STRUCTURAL_PATTERN.Decorator;

public class client {
    public static void main(String[] args) {
        
        NormalCoffeeMachine normalMachine = new NormalCoffeeMachine();
        EnhancedCoffeeMachine enhancedMachine = new EnhancedCoffeeMachine(normalMachine);

        normalMachine.makeSmallCoffee();
        normalMachine.makeMediumCoffee();
        enhancedMachine.makeLargeCoffee();
        enhancedMachine.makeMediumCoffee();

    }
}
