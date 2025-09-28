package STRUCTURAL_PATTERN.Facade;

public class client {
    public static void main(String[] args) {
        NetworkAccessFacade access = new NetworkAccessFacade();
        access.communicate();
    }
}
