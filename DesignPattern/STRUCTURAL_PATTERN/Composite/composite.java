package STRUCTURAL_PATTERN.Composite;

import java.util.ArrayList;

public class composite extends Equipment {
    private ArrayList<Equipment> equipmentList = new ArrayList<>();

    public composite( String name ) {
        super(name, 0);
    }

    public composite add(Equipment equipment) {
        equipmentList.add(equipment);
        return this;
    }

    @Override
    public int getPrice() {
        int totalPrice = 0;
        for (Equipment equipment : equipmentList) {
            totalPrice += equipment.getPrice();
        }
        return totalPrice;
    }
}
