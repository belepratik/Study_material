package STRUCTURAL_PATTERN.Proxy;

public class proxyImage implements image {
    private String imageName;
    private RealImage realImage;

    public proxyImage(String imageName) {
        this.imageName = imageName;
    }

    @Override
    public void display() {
        System.out.println("Proxy image: Checking if real image needs to be loaded for " + imageName);
        if (realImage == null) {
            realImage = new RealImage(imageName);
        }
        realImage.display();
        System.out.println("Proxy image: logging " + imageName);
    }
    
}
