package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public class myBattleShip extends myBasicSpaceShip {
    private List<Weapon> weapons;

    public myBattleShip(String name, int commissionYear, float maximalSpeed, 
        Set<? extends CrewMember> crewMembers, int maintenanceCost, List<Weapon> weapons)
    {
        super(name, commissionYear, maximalSpeed, crewMembers,
            myWeaponsList.getFirePower(weapons, 10) , maintenanceCost);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon()
    {
        return weapons;
    }

    @Override
    public String toString()
    {
        return super.toString() + "\n\tWeaponArray=" + weapons.toString();
    }
}
