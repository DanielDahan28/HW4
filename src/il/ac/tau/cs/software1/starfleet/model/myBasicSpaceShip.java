package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Set;

public abstract class myBasicSpaceShip implements Spaceship{
    public static final int BASIC_FIREPOWER = 10;
    
    private String name;
    private int commissionYear, firePower, maintenanceCost;
    private float maximalSpeed;
    private Set<CrewMember> crewMembers;
    public myBasicSpaceShip(String name, int commissionYear, float maximalSpeed, 
        Set<? extends CrewMember> crewMembers, int firePower, int maintenanceCost)
    {
        this.name = name;
        this.commissionYear = commissionYear;
        this.firePower = firePower;
        this.maintenanceCost = maintenanceCost;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = new HashSet<>(crewMembers);
    }
    
    @Override
	public String getName() {
		// TODO (Question 2): implement
		return name;
	}

	@Override
	public int getCommissionYear() {
		// TODO (Question 2): implement
		return commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		// TODO (Question 2): implement
		return maximalSpeed;
	}

	@Override
	public int getFirePower() {
		// TODO (Question 2): implement
		return firePower;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		// TODO (Question 2): implement
		return crewMembers;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		// TODO (Question 2): implement
		return maintenanceCost;
    }

    @Override
    public String toString()
    {
        return this.getClass().getSimpleName() +"\n\tName=" + name 
        + "\n\tCommissionYear=" + commissionYear + "\n\tMaximalSpeed=" 
        + maximalSpeed + "\n\tFirePower=" + firePower + "\n\tCrewMembers=" 
        + crewMembers.size() + "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
    }

    @Override
    public boolean equals(Object ship)
    {
        if(ship instanceof myBasicSpaceShip)
        {
            return this.name.equals(((myBasicSpaceShip)ship).getName());
        }
        return false;
    }

    @Override
    public int hashCode()
    {
        return this.name.hashCode();
    }

}
