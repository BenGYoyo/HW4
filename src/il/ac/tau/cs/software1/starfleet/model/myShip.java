package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myShip implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private static final int BUILT_IN_FIRE_POWER = 10;
    private Set<? extends CrewMember> crewMembers;

    protected myShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    public String getName() {
        return name;
    }

    public int getCommissionYear() {
        return commissionYear;
    }

    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    public int getFirePower() {
        return BUILT_IN_FIRE_POWER;
    }

    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }
    @Override
    public boolean equals(Object o) {
        
        if (!(o instanceof myShip)) {
            return false;
        }
        // 2. cast o
        myShip other = (myShip) o;
        // 3. compare the names
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        // the hash code of the name   
        return name.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
            + "\n\tName=" + getName()
            + "\n\tCommissionYear=" + getCommissionYear()
            + "\n\tMaximalSpeed=" + getMaximalSpeed()
            + "\n\tFirePower=" + getFirePower()
            + "\n\tCrewMembers=" + getCrewMembers().size()
            + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
    
}
