package il.ac.tau.cs.software1.starfleet.model;

import java.util.Collections;
import java.util.List;

public class myWeaponsList {

    public myWeaponsList(){
    }

    public static int getFirePower(List<Weapon> weapons, int base)
    {
        return base + weapons.stream().mapToInt(Weapon::getFirePower).sum();   
    } 

    public static int getAnnualMaintenanceCost(List<Weapon> weapons, int base)
    {
        return base + weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();   
    } 
}
