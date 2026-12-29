package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

public abstract class myBattleship extends myShip{
    private List<Weapon> weapons;

    protected myBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }


    protected int getWeaponsCost() {
    // sum of getAnnualMaintenanceCost() of all the weapons
        int weaponsCost = 0;
        for (Weapon weapon : weapons) {
            weaponsCost += weapon.getAnnualMaintenanceCost();
        }
        return weaponsCost;
    }
    @Override
    public String toString() {
        return super.toString()
            + "\n\tWeaponArray=" + weapons;
    }
}
    

