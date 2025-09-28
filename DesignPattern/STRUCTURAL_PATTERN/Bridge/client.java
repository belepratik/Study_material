package STRUCTURAL_PATTERN.Bridge;

public class client {
    public static void main(String[] args) {
        App app1 = new Facebook(new Android());
        app1.runApp();
        App app2 = new Instagram(new Android());
        app2.runApp();
        App app3 = new Facebook(new IOS()); 
        app3.runApp();
        App app4 = new Instagram(new IOS());
        app4.runApp();

    }
}
