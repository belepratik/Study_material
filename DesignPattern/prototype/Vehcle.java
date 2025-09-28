package prototype;

public abstract class Vehcle {
    public String model;
    public String color;

    public Vehcle() {
        
    }

    public Vehcle(Vehcle vehcle) {
        if (vehcle != null) {
            this.model = vehcle.model;
            this.color = vehcle.color;
        }   
    }
    public abstract Vehcle clone();

    public abstract boolean isClone(Vehcle vehcle);
}
