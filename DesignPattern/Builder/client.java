package Builder;

public class client {
    public static void main(String[] args) {
        // Create an apartment using the builder
        ApratmentBuilder builder = new ApratmentBuilder();
        Apartment ap1= builder
                .setSqm(75)
                .setRooms(3)
                .setCity("New York")
                .setArea("Manhattan")
                .setKitchen(true)
                .build();

        // Display the apartment details
        ap1.display();

        Apartment ap2= builder
                .setSqm(90)
                .setRooms(4)
                .setCity("New Orleans")
                .setArea("French Quarter")
                .setKitchen(false)
                .build();
                // Display the apartment details
        ap2.display();
    }
    
}
