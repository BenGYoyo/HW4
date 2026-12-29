package il.ac.tau.cs.software1.starfleet.model;
import java.util.Comparator;
import java.util.Map;


public class myRankComparator implements Comparator<Map.Entry<OfficerRank, Integer>> {
    @Override
    public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b) {
        // 1. by number of officers
        // 2. tie: by rank
        if (!a.getValue().equals(b.getValue())) {
            return Integer.compare(a.getValue(), b.getValue());
        } else {
            return a.getKey().compareTo(b.getKey());
        }
    }
}