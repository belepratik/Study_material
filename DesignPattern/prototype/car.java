package prototype;

public class car extends Vehcle {
    private String engineType;

    public car() {
        super();
    }

    public car(car c) {
        super(c);
        if (c != null) {
            this.engineType = c.engineType;
        }
    }

    public String getEngineType() {
        return engineType;
    }
    
    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    @Override
    public Vehcle clone() {
        return new car(this);
    }

    @Override
    public boolean isClone(Vehcle vehcle) {
        if (vehcle instanceof car) {
            car otherCar = (car) vehcle;
            return this.model != null && this.model.equals(otherCar.model) && // Check model
                   this.color != null && this.color.equals(otherCar.color) && // Check color
                   this.engineType != null && this.engineType.equals(otherCar.engineType);
        }
        return false;
    }
}
