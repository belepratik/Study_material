package prototype;

public class client {
    public static void main(String[] args) {
        // Example with Car
        car car1 = new car();
        car1.model = "Toyota";
        car1.color = "Red";
        car1.setEngineType("Hybrid"); // Set additional field for car
        car car2 = (car) car1.clone();
        System.out.println("Car 1 Model: " + car1.model + ", Color: " + car1.color + ", Engine: " + car1.getEngineType());
        System.out.println("Car 2 Model: " + car2.model + ", Color: " + car2.color + ", Engine: " + car2.getEngineType());
        System.out.println("Are car1 and car2 clones? " + car1.isClone(car2));

        // Example with Bicycle
        bicycle bicycle1 = new bicycle();
        bicycle1.model = "Mountain Bike";
        bicycle1.color = "Blue";
        bicycle1.setType("Off-road"); // Set additional field for bicycle
        bicycle1.setGearCount(21);    // Set additional field for bicycle
        bicycle bicycle2 = (bicycle) bicycle1.clone();
        System.out.println("Bicycle 1 Model: " + bicycle1.model + ", Color: " + bicycle1.color + ", Type: " + bicycle1.getType() + ", Gears: " + bicycle1.getGearCount());
        System.out.println("Bicycle 2 Model: " + bicycle2.model + ", Color: " + bicycle2.color + ", Type: " + bicycle2.getType() + ", Gears: " + bicycle2.getGearCount());
        System.out.println("Are bicycle1 and bicycle2 clones? " + bicycle1.isClone(bicycle2));
    }
}
