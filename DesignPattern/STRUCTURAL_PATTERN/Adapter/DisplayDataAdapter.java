package STRUCTURAL_PATTERN.Adapter;

import java.util.ArrayList;
import java.util.List;

public class DisplayDataAdapter implements DatabaseDataConverter {

    @Override
    public List<DisplayData3rdParty> convertData(List<DatabaseData> databaseDataList) {
        List<DisplayData3rdParty> returnList = new ArrayList<>();
        for(DatabaseData data : databaseDataList) {
            float index = data.position; // Assuming position maps to index
            String position = Integer.toString(data.amount);
            DisplayData3rdParty displayData = new DisplayData3rdParty(index, position);
            returnList.add(displayData);
        }
        return returnList;
    }
}
