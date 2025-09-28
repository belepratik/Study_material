package Builder;

public class ApratmentBuilder {
    private int sqm = -1;
    private int rooms = -1;
    private String City = "";
    private String area = "";
    private boolean kitchen = false;

    public ApratmentBuilder setSqm(int sqm) {
        this.sqm = sqm;
        return this;
    }
    public ApratmentBuilder setRooms(int rooms) {
        this.rooms = rooms;
        return this;
    }
    public ApratmentBuilder setCity(String city) {
        this.City = city;
        return this;
    }
    public ApratmentBuilder setArea(String area) {
        this.area = area;
        return this;
    }
    public ApratmentBuilder setKitchen(boolean kitchen) {
        this.kitchen = kitchen;
        return this;
    }
    public Apartment build() {
        Apartment ap =  new Apartment(sqm, rooms, City, area, kitchen);
        sqm = -1; // Reset to default
        rooms = -1; // Reset to default
        City = ""; // Reset to default
        area = ""; // Reset to default
        kitchen = false; // Reset to default
        return ap;
}
}
