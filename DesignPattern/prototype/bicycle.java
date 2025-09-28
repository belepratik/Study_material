package prototype;

public class bicycle extends Vehcle {
    private String type;
    private int gearCount;

    public bicycle() {
        super();
    }

    public bicycle(bicycle b) {
        super(b);
        if (b != null) {
            this.type = b.type;
            this.gearCount = b.gearCount;
        }
    }

    @Override
    public Vehcle clone() {
        return new bicycle(this);
    }

    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public int getGearCount() {
        return gearCount;
    }
    
    public void setGearCount(int gearCount) {
        this.gearCount = gearCount;
    }

    @Override
    public boolean isClone(Vehcle vehcle) {
        if (vehcle instanceof bicycle) {
            bicycle otherBicycle = (bicycle) vehcle;
            return this.model != null && this.model.equals(otherBicycle.model) && // Check model
                   this.color != null && this.color.equals(otherBicycle.color) && // Check color
                   this.type != null && this.type.equals(otherBicycle.type) &&   // Check type
                   this.gearCount == otherBicycle.gearCount;                    // Check gearCount
        }
        return false;
    }
}
