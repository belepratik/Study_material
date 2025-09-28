package STRUCTURAL_PATTERN.Adapter;

import java.util.List;

public class client {
    public static void main(String[] args) {
        DatabaseDataGenerator generator = new DatabaseDataGenerator();
        DisplayDataAdapter adapter = new DisplayDataAdapter();

        List<DisplayData3rdParty> displayDataList = adapter.convertData(generator.generateData());
        for (DisplayData3rdParty displayData : displayDataList) {
            displayData.displayData();
        }
    }
    
}
