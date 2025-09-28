package Builder;

public class Apartment{
    private int sqm;
    private int rooms;
    private String City;
    private String area;
    private boolean kitchen;

    public Apartment(int sqm, int rooms, String city, String area, boolean kitchen) {
        this.sqm = sqm;
        this.rooms = rooms;
        City = city;
        this.area = area;
        this.kitchen = kitchen;
    }
    
    public int getSqm() {
        return sqm;
    }

    //all other getters

    public void display(){
        System.out.println("");
        System.out.println("Apartment has: ");
        if(sqm != -1){
            System.out.println(sqm + " sqm");
        }
        if(rooms!= 1){
            System.out.println(rooms + " rooms");
        }
        if(City != ""){
        System.out.println("Apartment is in " + City);
        }
        if(area != ""){
            System.out.println("Apartment is in  " + area);
        }
        if(kitchen){
            System.out.println("Apartment has a kitchen");
        } else {
            System.out.println("Apartment does not have a kitchen");
        }
        System.out.println("");
    }
}