package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class myComparator implements Comparator<Spaceship> {
    public int compare(Spaceship ship1, Spaceship ship2)
    {
        int compared = Integer.compare(ship1.getFirePower(), ship2.getFirePower()) * -1;
        if(compared !=0)
            return compared;
        else
        {
            compared = Integer.compare(ship1.getCommissionYear(), ship2.getCommissionYear()) * -1;
            if(compared != 0)
                return compared;
            else
            {
                return ship1.getName().compareTo(ship2.getName());
            }
        }
            
    }
}
