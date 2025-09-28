package STRUCTURAL_PATTERN.Bridge;

public class Instagram implements App {
    private PhoneOS phoneOS;

    public Instagram(PhoneOS phoneOS) {
        this.phoneOS = phoneOS;
    }

    @Override
    public void runApp() {
        // Example usage of PhoneOS methods
        System.out.println();
        phoneOS.upload("Photo data");
        phoneOS.download("http://example.com/photo");
        phoneOS.display("Displaying photo data");
        System.out.println();
    }
    
}
