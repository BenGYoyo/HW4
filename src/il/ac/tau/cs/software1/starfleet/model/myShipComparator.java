package il.ac.tau.cs.software1.starfleet.model;
import java.util.Comparator;


public class myShipComparator implements Comparator<Spaceship> {
    @Override
    public int compare(Spaceship a, Spaceship b) {
        

        // 1. fire power, high to low. Different? return the answer
        // 2. commission year, late to early. Different? return the answer
        // 3. name, ascending

        if (a.getFirePower() != b.getFirePower()) {
            return Integer.compare(b.getFirePower(), a.getFirePower());
        } else if (a.getCommissionYear() != b.getCommissionYear()) {
            return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
        } else {
            return a.getName().compareTo(b.getName());
        }
    }        
}