package STRUCTURAL_PATTERN.Proxy;

public class client {
    public static void main(String[] args) {
        image im = new proxyImage("image.jpg");
        im.display();
        System.out.println("Image is loaded from cache.");
        im.display();
    }
}
