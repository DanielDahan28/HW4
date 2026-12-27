package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;
import java.util.Map;

public class myComparatorRanks implements Comparator<Map.Entry<OfficerRank, Integer>> {
    public int compare(Map.Entry<OfficerRank, Integer> e1, Map.Entry<OfficerRank, Integer>e2)
    {
        int compared = e1.getValue().compareTo(e2.getValue());
        if(compared != 0)
            return compared; 
        return e1.getKey().compareTo(e2.getKey());
    }
}
