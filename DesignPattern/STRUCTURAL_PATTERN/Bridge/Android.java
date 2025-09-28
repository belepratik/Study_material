package STRUCTURAL_PATTERN.Bridge;

public class Android implements PhoneOS {

    @Override
    public void upload(String data) {
        System.out.println("Uploading data to Android: " + data);
    }

    @Override
    public void download(String url) {
        System.out.println("Downloading from URL on Android: " + url);
    }

    @Override
    public void display(String data) {
        System.out.println("Displaying data on Android: " + data);
    }
    
}
