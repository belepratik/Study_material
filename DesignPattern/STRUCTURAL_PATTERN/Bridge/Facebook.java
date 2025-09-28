package STRUCTURAL_PATTERN.Bridge;

public class Facebook implements App {
    private PhoneOS phoneOS;

    public Facebook(PhoneOS phoneOS) {
        this.phoneOS = phoneOS;
    }

    @Override
    public void runApp() {
        System.out.println();
        String data = "Facebook data";
        phoneOS.upload(data);
        phoneOS.display(data);
        phoneOS.download("http://facebook.com/data");
        System.out.println();
    }
    
}
